package com.uecesar.scramovie.service;

import com.uecesar.scramovie.dto.login.LoginRequestDTO;
import com.uecesar.scramovie.dto.login.LoginResponseDTO;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO request);
    LoginResponseDTO refresh(String tokenRefresh);
}
