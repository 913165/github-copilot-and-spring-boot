package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

public interface ParcelClient {
    @GetExchange("/rates/{pin}")
    Rate rate(@PathVariable("pin") String pin);

    @GetExchange("/rates")
    List<Rate> rates();

    @PostExchange("/parcels")
    Parcel book(@RequestBody NewParcel parcel,
                @RequestHeader("Idempotency-Key") String key);
}
