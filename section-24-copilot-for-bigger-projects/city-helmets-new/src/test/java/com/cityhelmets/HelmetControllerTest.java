package com.cityhelmets;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(HelmetController.class)
class HelmetControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private HelmetService helmetService;

    @MockitoBean
    private PriceTag priceTag;

    @Test
    void showsAllHelmets() throws Exception {
        when(helmetService.all()).thenReturn(List.of(
                new Helmet("Road", "M", 30, LocalDate.of(2026, 11, 3))));
        mvc.perform(get("/helmets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Road"))
                .andExpect(jsonPath("$[0].checkedOn").value("2026-11-03"));
    }
}
