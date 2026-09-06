package com.uecesar.scramovie.service.impl;

import com.uecesar.scramovie.config.JwtTokenProvider;
import com.uecesar.scramovie.dto.login.LoginRequestDTO;
import com.uecesar.scramovie.dto.login.LoginResponseDTO;
import com.uecesar.scramovie.repository.UserRepository;
import com.uecesar.scramovie.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        if (authenticate(request.getUsername(), request.getPassword())) {
            return generateSession(request.getUsername());
        }
        throw new RuntimeException("Credenciales inválidas");
    }

    @Override
    public LoginResponseDTO refresh(String tokenRefresh) {
        if (tokenProvider.validateToken(tokenRefresh)) {
            String username = tokenProvider.getUsernameFromToken(tokenRefresh);
            return generateSession(username);
        }
        throw new RuntimeException("Token de refresco inválido");
    }

    private boolean authenticate(String username, String password) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    String storedHash = user.getPassword();
                    boolean matches = passwordEncoder.matches(password, storedHash);

                    // ESTO TE DARÁ LA RESPUESTA
                    System.out.println("DEBUG: Comparing password '" + password + "' with hash '" + storedHash + "'");
                    System.out.println("DEBUG: Result: " + matches);

                    return matches;
                })
                .orElse(false);
    }

    private LoginResponseDTO generateSession(String username) {
        String accessToken = tokenProvider.generateAccessToken(username);
        String refreshToken = tokenProvider.generateRefreshToken(username);

        return LoginResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .username(username)
                .build();
    }
}
