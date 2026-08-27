package com.uecesar.scramovie.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginRequest {
    @Schema(example = "admin")
    private String username;
    @Schema(example = "admin")
    private String password;
}
