package com.pethotel;

import java.util.Locale;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class HotelUserService implements UserDetailsService {
    private final AppUserRepository users;

    public HotelUserService(AppUserRepository users) {
        this.users = users;
    }

    @Override
    public HotelUser loadUserByUsername(String email) {
        String normalized = email.trim().toLowerCase(Locale.ROOT);
        AppUser user = users.findByEmail(normalized)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new HotelUser(user);
    }
}
