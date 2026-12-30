package com.cityworkshop;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.ObjectNode;

import static java.nio.charset.StandardCharsets.UTF_8;

public class WorkshopServer {
    private static final JsonMapper JSON = JsonMapper.builder().build();
    private final Path csv;

    private record Repair(String bike, String problem, String date, String state) {}

    private WorkshopServer(Path csv) {
        this.csv = csv;
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: WorkshopServer <workshop.csv>");
            System.exit(1);
        }
        var out = new PrintStream(new FileOutputStream(FileDescriptor.out), true, UTF_8);
        System.setOut(System.err);
        var server = new WorkshopServer(Path.of(args[0]));
        var in = new BufferedReader(new InputStreamReader(System.in, UTF_8));
        for (String line = in.readLine(); line != null; line = in.readLine()) {
            if (line.isBlank()) continue;
            var answer = server.handle(line);
            if (answer != null) {
                out.print(JSON.writeValueAsString(answer) + "\n");
                out.flush();
            }
        }
    }

    private ObjectNode handle(String line) {
        JsonNode request;
        try {
            request = JSON.readTree(line);
        } catch (JacksonException e) {
            return error(null, -32700, "Parse error");
        }
        if (!request.path("method").isString()) return error(null, -32600, "Invalid request");
        if (!request.has("id")) return null;
        var id = request.get("id");
        var method = request.get("method").stringValue();
        var params = request.path("params");
        return switch (method) {
            case "initialize" -> initialize(id, params);
            case "ping" -> result(id, JSON.createObjectNode());
            case "tools/list" -> listTools(id);
            case "tools/call" -> callTool(id, params);
            default -> error(id, -32601, "Method not found: " + method);
        };
    }

    private ObjectNode initialize(JsonNode id, JsonNode params) {
        var result = JSON.createObjectNode();
        result.put("protocolVersion", params.path("protocolVersion").asString("2025-06-18"));
        result.putObject("capabilities").putObject("tools");
        result.putObject("serverInfo").put("name", "city-workshop").put("version", "1.0.0");
        return result(id, result);
    }

    private ObjectNode listTools(JsonNode id) {
        var result = JSON.createObjectNode();
        var tools = result.putArray("tools");
        addTool(tools.addObject(), "bikes_in_repair",
            "Lists all bikes with an open repair: bike, problem and ready date. Use it for questions "
            + "about current work, what is in the workshop, or when a bike will be ready.");
        var schema = addTool(tools.addObject(), "repair_history",
            "Lists the finished (old) repairs of one bike with problem and date. Use it when asked "
            + "what was fixed before or whether a problem is recurring. Not for open repairs.");
        schema.withObjectProperty("properties").putObject("bike")
            .put("type", "string").put("description", "Bike name, for example City Bike");
        schema.putArray("required").add("bike");
        return result(id, result);
    }

    private ObjectNode addTool(ObjectNode tool, String name, String description) {
        tool.put("name", name).put("description", description);
        tool.putObject("annotations").put("readOnlyHint", true);
        var schema = tool.putObject("inputSchema").put("type", "object");
        schema.putObject("properties");
        return schema;
    }

    private ObjectNode callTool(JsonNode id, JsonNode params) {
        var name = params.path("name").asString("");
        var bike = params.path("arguments").path("bike").asString("").strip();
        try {
            return switch (name) {
                case "bikes_in_repair" -> text(id, format("OPEN", null, "ready"), false);
                case "repair_history" -> bike.isEmpty()
                    ? text(id, "Missing input: bike", true)
                    : text(id, format("DONE", bike, "repaired"), false);
                default -> error(id, -32602, "Unknown tool: " + name);
            };
        } catch (IOException | IllegalArgumentException e) {
            System.err.println(e);
            return text(id, "Cannot read workshop data: " + e.getMessage(), true);
        }
    }

    private String format(String state, String bike, String dateLabel) throws IOException {
        var lines = load().stream()
            .filter(r -> r.state().equals(state))
            .filter(r -> bike == null || r.bike().equalsIgnoreCase(bike))
            .sorted(Comparator.comparing(Repair::date))
            .map(r -> r.bike() + ": " + r.problem() + " (" + dateLabel + " " + r.date() + ")")
            .toList();
        return lines.isEmpty() ? "No matching repairs found." : String.join("\n", lines);
    }

    private List<Repair> load() throws IOException {
        return Files.readAllLines(csv).stream()
            .map(line -> line.replace("\uFEFF", "").strip())
            .filter(line -> !line.isEmpty())
            .map(line -> {
                var f = line.split("\\s*;\\s*", -1);
                if (f.length != 4 || !(f[3].equals("OPEN") || f[3].equals("DONE")))
                    throw new IllegalArgumentException("Bad line: " + line);
                return new Repair(f[0], f[1], f[2], f[3]);
            })
            .toList();
    }

    private ObjectNode text(JsonNode id, String text, boolean isError) {
        var result = JSON.createObjectNode().put("isError", isError);
        result.putArray("content").addObject().put("type", "text").put("text", text);
        return result(id, result);
    }

    private ObjectNode result(JsonNode id, ObjectNode result) {
        var answer = JSON.createObjectNode().put("jsonrpc", "2.0");
        answer.set("id", id);
        answer.set("result", result);
        return answer;
    }

    private ObjectNode error(JsonNode id, int code, String message) {
        var answer = JSON.createObjectNode().put("jsonrpc", "2.0");
        answer.set("id", id);
        answer.putObject("error").put("code", code).put("message", message);
        return answer;
    }
}
