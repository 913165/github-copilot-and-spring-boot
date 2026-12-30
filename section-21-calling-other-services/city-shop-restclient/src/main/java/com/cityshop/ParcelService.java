package com.cityshop;

import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ParcelService {
    private final RestClient client;

    public ParcelService(RestClient.Builder builder,
                         @Value("${parcel.url}") String url) {
        this.client = builder.baseUrl(url).build();
    }

    public Rate rate(String pin) {
        return client.get()
                .uri("/rates/{pin}", pin)
                .retrieve()
                .onStatus(status -> status.value() == 404, (request, response) -> {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "We do not deliver to " + pin);
                })
                .body(Rate.class);
    }

    public List<Rate> rates() {
        return client.get()
                .uri("/rates")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Rate>>() {});
    }

    public Tracking track(String number) {
        return client.get()
                .uri("/track/{number}", number)
                .retrieve()
                .body(Tracking.class);
    }
}
