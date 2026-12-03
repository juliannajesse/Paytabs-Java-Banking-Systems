package com.paytabs.banking_system.controller;

import com.paytabs.banking_system.model.LoginRequest;
import com.paytabs.banking_system.model.User;
import com.paytabs.banking_system.service.UserService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        User user = userService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        if (user == null) {
            return ResponseEntity.badRequest().body(
                    Map.of("success", false,
                           "message", "Invalid username or password")
            );
        }

        return ResponseEntity.ok(
                Map.of(
                        "success", true,
                        "message", "Login successful",
                        "username", user.getUsername(),
                        "role", user.getRole().toString()
                )
        );
    }
}