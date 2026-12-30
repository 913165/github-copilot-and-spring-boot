package com.pethotel;

import java.util.Locale;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {
    private final AppUserRepository users;
    private final PasswordEncoder passwords;

    public UserRegistrationService(
        AppUserRepository users, PasswordEncoder passwords
    ) {
        this.users = users;
        this.passwords = passwords;
    }

    public void register(NewUser request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        if (users.findByEmail(email).isPresent()) {
            throw new EmailAlreadyUsedException();
        }

        AppUser user = new AppUser(
            request.name(), email, request.phone(),
            passwords.encode(request.password()), Role.CUSTOMER
        );
        try {
            users.saveAndFlush(user);
        } catch (DataIntegrityViolationException ex) {
            if (users.findByEmail(email).isPresent()) {
                throw new EmailAlreadyUsedException();
            }
            throw ex;
        }
    }
}
