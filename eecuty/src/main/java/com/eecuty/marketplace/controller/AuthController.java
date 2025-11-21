
package com.eecuty.marketplace.controller;

import com.eecuty.marketplace.dto.LoginRequest;
import com.eecuty.marketplace.dto.RegisterRequest;
import com.eecuty.marketplace.model.User;
import com.eecuty.marketplace.service.AuthService;
import com.eecuty.marketplace.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = new User(req.getNome(), req.getEmail(), req.getUsername(), req.getPassword());
        User created = userService.register(u);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String token = authService.login(req.getUsername(), req.getPassword());
        return ResponseEntity.ok(java.util.Map.of("token", token));
    }
}
