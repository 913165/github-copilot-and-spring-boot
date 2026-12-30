package com.pethotel;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeController {
    @GetMapping("/api/me")
    public MeView me(@AuthenticationPrincipal HotelUser user) {
        return new MeView(user.getName(), user.getRole());
    }

    public record MeView(String name, Role role) {
    }
}
