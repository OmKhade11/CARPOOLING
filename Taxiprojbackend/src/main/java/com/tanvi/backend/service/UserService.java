package com.tanvi.backend.service;

import com.tanvi.backend.model.User;
import com.tanvi.backend.security.Role;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final List<User> users = List.of(
            new User(1L, "user@test.com", "user123", Role.USER),
            new User(3L, "admin@test.com", "admin123", Role.ADMIN)
    );

    public Optional<User> findByEmail(String email) {
        return users.stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst();
    }
}