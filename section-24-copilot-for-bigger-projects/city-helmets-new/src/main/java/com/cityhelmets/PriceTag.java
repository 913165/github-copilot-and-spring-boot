package com.cityhelmets;

import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
class PriceTag {

    private final ObjectMapper mapper;

    PriceTag(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    String text(Helmet helmet) {
        try {
            return mapper.writeValueAsString(helmet);
        } catch (JacksonException e) {
            throw new IllegalStateException("no tag for "
                    + helmet.getName(), e);
        }
    }
}
