package com.tanvi.backend.controller;

import com.tanvi.backend.security.JwtUtil;

import com.tanvi.backend.dto.LoginRequest;
import com.tanvi.backend.dto.LoginResponse;
import com.tanvi.backend.model.User;
import com.tanvi.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        User user = userService.findByEmail(request.email)
                .filter(u -> u.getPassword().equals(request.password))
                .orElse(null);

        if (user == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        String token = JwtUtil.generateToken(
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(new LoginResponse(token));
    }
}




