package org.kv.auth_service.service;

import org.kv.auth_service.dto.AuthResponseDTO;
import org.kv.auth_service.dto.LoginRequestDTO;
import org.kv.auth_service.dto.RegisterRequestDTO;
import org.kv.auth_service.dto.UserDTO;

public interface AuthService {
    UserDTO registerUser(RegisterRequestDTO request);
    AuthResponseDTO login(LoginRequestDTO request);
    AuthResponseDTO refreshAccessToken(String refreshToken);
    UserDTO fetchCurrentUser();
    UserDTO fetchUserById(Long id);
}
