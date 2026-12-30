package com.cityhelmets;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class PriceTag {

    private final ObjectMapper mapper;

    public PriceTag(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public String text(Helmet helmet) {
        try {
            return mapper.writeValueAsString(helmet);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("no tag for "
                    + helmet.getName(), e);
        }
    }
}
