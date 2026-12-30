package com.cityclinic;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class StaffData implements ApplicationRunner {

    private final AppUserRepository users;
    private final PasswordEncoder encoder;
    private final Environment environment;

    public StaffData(AppUserRepository users, PasswordEncoder encoder,
            Environment environment) {
        this.users = users;
        this.encoder = encoder;
        this.environment = environment;
    }

    @Override
    public void run(ApplicationArguments args) {
        create("meera", "DOCTOR");
        create("brian", "RECEPTION");
    }

    private void create(String username, String role) {
        if (users.existsByUsername(username)) {
            return;
        }
        String password = environment.getRequiredProperty(
                "clinic.password." + username);
        users.save(new AppUser(username, encoder.encode(password), role));
    }
}
