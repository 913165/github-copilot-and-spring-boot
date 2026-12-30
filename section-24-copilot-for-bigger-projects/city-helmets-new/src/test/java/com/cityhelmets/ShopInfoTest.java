package com.cityhelmets;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
class ShopInfoTest {

    @Autowired
    private ObjectMapper mapper;

    @Test
    void theShopLooksLikeBefore() {
        assertEquals("""
                {"name":"City Helmets","street":"Park Road 5",\
                "city":"Pune"}""", mapper.writeValueAsString(new ShopInfo()));
    }
}
