package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.config.JwtTokenProvider;
import com.uecesar.scramovie.dto.*;
import com.uecesar.scramovie.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenProvider tokenProvider;
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@RequestBody LoginRequest credentials) {
        if (authenticationService.authenticate(credentials.getUsername(), credentials.getPassword())) {
            String username = credentials.getUsername();
            String accessToken = tokenProvider.generateAccessToken(username);
            String refreshToken = tokenProvider.generateRefreshToken(username);
            
            LoginResponseDTO responseData = LoginResponseDTO.builder()
                    .accessToken(accessToken)
                    .refreshToken(refreshToken)
                    .username(username)
                    .build();
                    
            return ResponseEntity.ok(ApiResponse.success(responseData, "Login exitoso"));
        }
        return ResponseEntity.status(401).body(ApiResponse.error(401, "Credenciales inválidas"));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<Map<String, String>>> refresh(@RequestBody TokenRefreshRequest tokenRequest) {
        String refreshToken = tokenRequest.getRefreshToken();
        if (tokenProvider.validateToken(refreshToken)) {
            String username = tokenProvider.getUsernameFromToken(refreshToken);
            String newAccessToken = tokenProvider.generateAccessToken(username);
            return ResponseEntity.ok(ApiResponse.success(Map.of("accessToken", newAccessToken), "Token renovado"));
        }
        return ResponseEntity.status(401).body(ApiResponse.error(401, "Token de refresco inválido"));
    }
}
