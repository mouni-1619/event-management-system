package org.kv.auth_service.controller;

import lombok.RequiredArgsConstructor;
import org.kv.auth_service.dto.*;
import org.kv.auth_service.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public UserDTO register(@RequestBody RegisterRequestDTO request) {
        return authService.registerUser(request);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthResponseDTO refresh(@RequestParam String refreshToken) {
        return authService.refreshAccessToken(refreshToken);
    }

    @GetMapping("/me")
    public UserDTO getCurrentUser() {
        return authService.fetchCurrentUser();
    }

    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        return authService.fetchUserById(id);
    }
}
