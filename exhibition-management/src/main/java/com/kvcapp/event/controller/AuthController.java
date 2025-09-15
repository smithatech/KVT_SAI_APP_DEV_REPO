package com.kvcapp.event.controller;

import com.kvcapp.event.dto.AuthDtos;
import com.kvcapp.event.entity.AppUser;
import com.kvcapp.event.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    @Value("${security.mock.token}")
    private String mockToken;

    public AuthController(UserService userService) { this.userService = userService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Validated AuthDtos.RegisterUser req) {
        try {
            AppUser u = userService.register(req.email, req.password, req.fullName, req.preferredLanguage);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new AuthDtos.TokenResponse(mockToken, u.getUserId(), u.getRole()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", ex.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Validated AuthDtos.LoginUser req) {
        return userService.findByEmail(req.email)
                .filter(u -> u.getPassword().equals(req.password))
                .<ResponseEntity<?>>map(u -> ResponseEntity.ok(new AuthDtos.TokenResponse(mockToken, u.getUserId(), u.getRole())))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(java.util.Map.of("error", "Invalid credentials")));
    }
}
