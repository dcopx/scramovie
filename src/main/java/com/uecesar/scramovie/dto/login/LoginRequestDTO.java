package com.uecesar.scramovie.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class LoginRequestDTO {
    @Schema(example = "admin")
    private String username;
    @Schema(example = "admin")
    private String password;
}
