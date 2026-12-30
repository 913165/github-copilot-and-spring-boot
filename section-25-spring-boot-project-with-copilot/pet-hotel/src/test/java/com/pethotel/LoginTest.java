package com.pethotel;

import jakarta.servlet.http.Cookie;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.response
    .SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response
    .SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request
    .MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result
    .MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:h2:mem:logintest;DB_CLOSE_DELAY=-1",
    "hotel.staff.email=staff@example.com",
    "hotel.staff.password=staff-password"
})
@AutoConfigureMockMvc
@Transactional
class LoginTest {
    @Autowired private MockMvc mvc;
    @Autowired private AppUserRepository users;

    @Test
    void a_wrong_password_does_not_get_in() throws Exception {
        mvc.perform(login("staff@example.com", "wrong-password"))
            .andExpect(unauthenticated());
    }

    @Test
    void a_new_customer_registers_and_logs_in_with_the_real_password()
        throws Exception {
        mvc.perform(registration("New@Example.com", "")
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token"))
            .andExpect(status().isCreated());
        mvc.perform(login("new@example.com", "customer-password"))
            .andExpect(authenticated().withUsername("new@example.com"));
    }

    @Test
    void a_submitted_staff_role_still_creates_a_customer() throws Exception {
        mvc.perform(registration("role@example.com", ",\"role\":\"STAFF\"")
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token")).andExpect(status().isCreated());
        assertEquals(Role.CUSTOMER,
            users.findByEmail("role@example.com").orElseThrow().getRole());
    }

    @Test
    void a_post_without_a_csrf_token_is_refused() throws Exception {
        mvc.perform(registration("csrf@example.com", ""))
            .andExpect(status().isUnauthorized());
        assertTrue(users.findByEmail("csrf@example.com").isEmpty());
    }

    private MockHttpServletRequestBuilder registration(String email, String role) {
        String body = """
            {"name":"Customer","email":"%s","phone":"555-0101",
             "password":"customer-password"%s}
            """.formatted(email, role);
        return post("/api/users")
            .contentType(MediaType.APPLICATION_JSON).content(body);
    }

    private MockHttpServletRequestBuilder login(String email, String password) {
        return post("/login")
            .cookie(new Cookie("XSRF-TOKEN", "test-token"))
            .header("X-XSRF-TOKEN", "test-token")
            .param("email", email).param("password", password);
    }
}
