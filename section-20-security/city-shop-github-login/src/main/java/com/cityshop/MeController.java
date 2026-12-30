package com.cityshop;

import org.springframework.security.oauth2.client.authentication.
        OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {

    @GetMapping("/me")
    public Me me(OAuth2AuthenticationToken authentication) {
        OAuth2User user = authentication.getPrincipal();
        String provider = authentication.getAuthorizedClientRegistrationId();
        String name = user.getAttribute("name");

        if ((name == null || name.isBlank()) && "github".equals(provider)) {
            name = user.getAttribute("login");
        }
        if (name == null || name.isBlank()) {
            name = user.getName();
        }

        return new Me(name, user.getAttribute("email"), provider);
    }

    public record Me(String name, String email, String provider) {}
}
