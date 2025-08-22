package org.kv.auth_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.kv.auth_service.dao.UserDao;
import org.kv.auth_service.dto.*;
import org.kv.auth_service.entity.UserEntity;
import org.kv.auth_service.entity.enums.UserStatus;
import org.kv.auth_service.service.AuthService;
import org.kv.auth_service.util.JwtUtil;
import org.kv.auth_service.util.MapperUtil;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserDao userDao;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDTO registerUser(RegisterRequestDTO request) {
        if (userDao.emailIsExist(request.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        UserEntity user = UserEntity.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(request.getRole())
                .status(UserStatus.ACTIVE)
                .build();

        UserEntity savedUser = userDao.save(user);

        return MapperUtil.toUserDTO(savedUser);
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        UserEntity user = userDao.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String accessToken = jwtUtil.generateAccessToken(user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());

        return new AuthResponseDTO(accessToken, refreshToken, "Login successful");
    }

    @Override
    public AuthResponseDTO refreshAccessToken(String refreshToken) {
        if (jwtUtil.isTokenExpired(refreshToken)) {
            throw new RuntimeException("Refresh token expired");
        }
        String username = jwtUtil.getUsernameFromToken(refreshToken);
        String newAccessToken = jwtUtil.generateAccessToken(username);
        return new AuthResponseDTO(newAccessToken, refreshToken, "Access token refreshed");
    }

    @Override
    public UserDTO fetchCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity user = userDao.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return MapperUtil.toUserDTO(user);
    }

    @Override
    public UserDTO fetchUserById(Long id) {
        UserEntity user = userDao.getUserById(id)
                .orElseThrow(() -> new RuntimeException("Id is invalid"));
        return MapperUtil.toUserDTO(user);
    }
}
