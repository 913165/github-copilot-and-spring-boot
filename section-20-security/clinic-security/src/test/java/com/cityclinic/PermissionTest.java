package com.cityclinic;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request
        .SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request
        .SecurityMockMvcRequestPostProcessors.user;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(VisitController.class)
@Import(SecurityConfig.class)
class PermissionTest {

    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    private VisitService visits;

    @ParameterizedTest
    @CsvSource({
        "nobody, -, GET, /visits?doctor=meera, 401",
        "meera, DOCTOR, GET, /visits?doctor=meera, 200",
        "meera, DOCTOR, GET, /visits?doctor=carter, 403",
        "brian, RECEPTION, GET, /visits?doctor=meera, 200",
        "meera, DOCTOR, DELETE, /visits/1, 403",
        "brian, RECEPTION, DELETE, /visits/1, 204"
    })
    void permissions(String who, String role, String method,
            String address, int status) {
        var request = mvc.method(HttpMethod.valueOf(method))
                .uri(address)
                .param("date", "2027-01-05")
                .with(csrf());

        if (who.equals("nobody")) {
            request.accept(MediaType.APPLICATION_JSON);
        } else {
            request.with(user(who).roles(role));
        }

        assertThat(request).hasStatus(status);
    }
}
