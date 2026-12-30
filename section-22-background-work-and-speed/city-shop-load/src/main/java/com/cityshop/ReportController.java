package com.cityshop;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {

    private final JdbcClient jdbc;

    public ReportController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @ConcurrencyLimit(10)
    @GetMapping("/report")
    public String report() {
        jdbc.sql("CALL SLEEP(1000)").query().listOfRows();
        return "report is ready";
    }
}
