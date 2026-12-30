package com.pethotel;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRegistrationService registration;

    public UserController(UserRegistrationService registration) {
        this.registration = registration;
    }

    @PostMapping
    public ResponseEntity<Void> register(@Valid @RequestBody NewUser request) {
        registration.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
