package com.pethotel;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class StaffAccount implements CommandLineRunner {
    private final AppUserRepository users;
    private final PasswordEncoder passwords;
    private final String email;
    private final String password;

    public StaffAccount(
        AppUserRepository users,
        PasswordEncoder passwords,
        @Value("${hotel.staff.email}") String email,
        @Value("${hotel.staff.password}") String password
    ) {
        this.users = users;
        this.passwords = passwords;
        this.email = email.trim().toLowerCase(Locale.ROOT);
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (email.isBlank() || password.isBlank()) {
            throw new IllegalStateException("Staff credentials must not be blank");
        }
        if (users.findByEmail(email).isEmpty()) {
            users.save(new AppUser(
                "Staff", email, "", passwords.encode(password), Role.STAFF
            ));
        }
    }
}
