package com.cityshop;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class PaperWrap implements Wrapping {
    @Override
    public String wrap(String gift) {
        return gift + " in blue paper";
    }
}
