package com.uecesar.scramovie.controller;

import com.uecesar.scramovie.config.JwtTokenProvider;
import com.uecesar.scramovie.dto.*;
import com.uecesar.scramovie.dto.login.LoginRequestDTO;
import com.uecesar.scramovie.dto.login.LoginResponseDTO;
import com.uecesar.scramovie.dto.login.TokenRefreshRequestDTO;
import com.uecesar.scramovie.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenProvider tokenProvider;
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@RequestBody LoginRequestDTO request) {
        LoginResponseDTO response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> refresh(@RequestBody TokenRefreshRequestDTO tokenRequest) {
        LoginResponseDTO response = authService.refresh(tokenRequest.getRefreshToken());
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
