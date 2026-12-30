package com.cityshop;

import org.springframework.stereotype.Component;

@Component
public class BoxWrap implements Wrapping {
    @Override
    public String wrap(String gift) {
        return gift + " in a wooden box";
    }
}
