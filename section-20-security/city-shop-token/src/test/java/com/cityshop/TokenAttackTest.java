package com.cityshop;

import com.jayway.jsonpath.JsonPath;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "shop.password.lara=test-password",
        "shop.jwt.secret=test-secret-at-least-32-bytes-long"
})
@AutoConfigureMockMvc
class TokenAttackTest {
    private static final String PRODUCT =
            "{\"name\":\"Test product\",\"price\":10}";

    @Autowired
    MockMvcTester mvc;

    @Autowired
    JwtEncoder encoder;

    @Test
    void validTokenCreatesProduct() throws Exception {
        assertThat(post(login())).hasStatus(HttpStatus.CREATED);
    }

    @Test
    void noTokenIsRejected() {
        assertThat(post(null)).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void modifiedRoleIsRejected() throws Exception {
        String[] parts = login().split("\\.", -1);
        String payload = new String(
                Base64.getUrlDecoder().decode(parts[1]),
                StandardCharsets.UTF_8);
        assertThat(payload).contains("ROLE_USER");
        parts[1] = base64(payload.replace("ROLE_USER", "ROLE_ADMIN"));

        assertThat(post(String.join(".", parts)))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void expiredTokenIsRejected() {
        Instant yesterday = Instant.now().minusSeconds(86400);
        assertThat(post(signed(encoder, yesterday)))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void wrongKeyIsRejected() {
        var key = new SecretKeySpec(
                "another-test-key-at-least-32-bytes-long"
                        .getBytes(StandardCharsets.UTF_8),
                "HmacSHA256");
        var wrongEncoder = NimbusJwtEncoder.withSecretKey(key).build();

        assertThat(post(signed(wrongEncoder, Instant.now().plusSeconds(900))))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void unsignedTokenIsRejected() throws Exception {
        String payload = login().split("\\.", -1)[1];
        String token = base64("{\"alg\":\"none\"}") + "." + payload + ".";

        assertThat(post(token)).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    private String login() throws Exception {
        MvcTestResult result = mvc.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"lara","password":"test-password"}
                        """)
                .exchange();
        assertThat(result).hasStatus(HttpStatus.OK);
        return JsonPath.read(result.getResponse().getContentAsString(),
                "$.token");
    }

    private MvcTestResult post(String token) {
        var request = mvc.post().uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(PRODUCT);
        if (token != null) {
            request.header("Authorization", "Bearer " + token);
        }
        return request.exchange();
    }

    private String signed(JwtEncoder signer, Instant expiresAt) {
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject("lara")
                .issuedAt(Instant.now().minusSeconds(172800))
                .expiresAt(expiresAt)
                .claim("roles", new String[] {"ROLE_ADMIN"})
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        return signer.encode(JwtEncoderParameters.from(header, claims))
                .getTokenValue();
    }

    private String base64(String text) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }
}
