package com.cityshop;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.
        SecurityMockMvcRequestPostProcessors.oauth2Login;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.oauth2.client.
        CommonOAuth2Provider;
import org.springframework.security.oauth2.client.registration.
        ClientRegistration;
import org.springframework.security.oauth2.client.registration.
        ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.
        InMemoryClientRegistrationRepository;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(
        controllers = MeController.class,
        properties = {
            "GITHUB_CLIENT_ID=test",
            "GITHUB_CLIENT_SECRET=test",
            "GOOGLE_CLIENT_ID=test",
            "GOOGLE_CLIENT_SECRET=test"
        }
)
@Import({SecurityConfig.class, MeControllerTest.Clients.class})
class MeControllerTest {

    @Autowired
    MockMvcTester mvc;

    @Test
    void githubUsesLoginWhenNameIsMissing() {
        var result = mvc.get().uri("/me")
                .with(oauth2Login()
                        .clientRegistration(registration(
                                CommonOAuth2Provider.GITHUB, "github"))
                        .attributes(attributes -> {
                            attributes.clear();
                            attributes.put("sub", "github-1");
                            attributes.put("login", "lucy");
                        }))
                .exchange();

        assertThat(result).hasStatusOk();
        assertThat(result).bodyJson().isEqualTo("""
                {
                  "name": "lucy",
                  "email": null,
                  "provider": "github"
                }
                """);
    }

    @Test
    void googleReturnsNameAndEmail() {
        var result = mvc.get().uri("/me")
                .with(oauth2Login()
                        .clientRegistration(registration(
                                CommonOAuth2Provider.GOOGLE, "google"))
                        .attributes(attributes -> {
                            attributes.clear();
                            attributes.put("sub", "google-1");
                            attributes.put("name", "Lucy Smith");
                            attributes.put("email", "lucy@example.com");
                        }))
                .exchange();

        assertThat(result).hasStatusOk();
        assertThat(result).bodyJson().isEqualTo("""
                {
                  "name": "Lucy Smith",
                  "email": "lucy@example.com",
                  "provider": "google"
                }
                """);
    }

    @Test
    void anonymousUserIsRedirectedToLogin() {
        var result = mvc.get().uri("/me").exchange();

        assertThat(result).hasStatus(302);
        assertThat(result.getResponse().getRedirectedUrl())
                .isEqualTo("/login");
    }

    private static ClientRegistration registration(
            CommonOAuth2Provider provider, String id) {
        return provider.getBuilder(id)
                .clientId("test")
                .clientSecret("test")
                .build();
    }

    @TestConfiguration(proxyBeanMethods = false)
    static class Clients {

        @Bean
        ClientRegistrationRepository clientRegistrationRepository() {
            return new InMemoryClientRegistrationRepository(
                    registration(CommonOAuth2Provider.GITHUB, "github"),
                    registration(CommonOAuth2Provider.GOOGLE, "google"));
        }
    }
}
