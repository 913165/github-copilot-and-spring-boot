package com.cityparcel;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ParcelController implements Filter {
    public record Rate(String pin, int days, int price) {}
    public record Booking(String pin, String product) {}
    public record Parcel(String number, String pin, String product) {}
    public record Stop(String city, String at) {}
    public record Track(String parcel_no, String status, String eta,
                        double weight_kg, List<Stop> stops) {}

    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    private final List<Rate> rates = List.of(
            new Rate("400706", 1, 40),
            new Rate("560001", 3, 90),
            new Rate("110001", 4, 120),
            new Rate("999999", 5, 150),
            new Rate("888888", 2, 70)
    );
    private final List<Parcel> parcels = new ArrayList<>();
    private final Map<String, Parcel> bookings = new HashMap<>();
    private final AtomicInteger attempts = new AtomicInteger();
    private long nextNumber = 1001;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain) throws IOException, ServletException {
        HttpServletRequest http = (HttpServletRequest) request;
        System.out.println(LocalTime.now().format(TIME) + " "
                + http.getMethod() + " " + http.getRequestURI());
        String key = System.getenv("PARCEL_KEY");
        if (key == null || key.isBlank()
                || !key.equals(http.getHeader("X-Shop-Key"))) {
            ((HttpServletResponse) response).sendError(401);
            return;
        }
        chain.doFilter(request, response);
    }

    @GetMapping("/rates")
    public List<Rate> rates() {
        return rates;
    }

    @GetMapping("/rates/{pin}")
    public Rate rate(@PathVariable("pin") String pin)
            throws InterruptedException {
        if (pin.equals("999999")) {
            Thread.sleep(30_000);
        }
        if (pin.equals("888888")
                && attempts.getAndUpdate(n -> (n + 1) % 3) < 2) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE);
        }
        return rates.stream()
                .filter(rate -> rate.pin().equals(pin))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND));
    }

    @PostMapping("/parcels")
    public ResponseEntity<Parcel> book(@RequestBody Booking booking,
            @RequestHeader(value = "Idempotency-Key", required = false)
            String key) throws InterruptedException {
        Parcel parcel;
        boolean alreadyBooked;
        synchronized (this) {
            alreadyBooked = key != null && bookings.containsKey(key);
            parcel = save(booking, key);
        }
        if (!alreadyBooked && "777777".equals(booking.pin())) {
            Thread.sleep(5_000);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(parcel);
    }

    private synchronized Parcel save(Booking booking, String key) {
        if (key != null && bookings.containsKey(key)) {
            return bookings.get(key);
        }
        Parcel parcel = new Parcel("CP-" + nextNumber++,
                booking.pin(), booking.product());
        parcels.add(parcel);
        if (key != null) {
            bookings.put(key, parcel);
        }
        return parcel;
    }

    @GetMapping("/parcels")
    public synchronized List<Parcel> parcels() {
        return List.copyOf(parcels);
    }

    @GetMapping("/track/{number}")
    public Track track(@PathVariable("number") String number) {
        if (!number.equals("CP-1001")) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return new Track("CP-1001", "ON_THE_WAY", "2027-01-08", 2.4,
                List.of(new Stop("Pune", "2027-01-06T09:30:00"),
                        new Stop("Bengaluru", "2027-01-07T18:05:00")));
    }
}
