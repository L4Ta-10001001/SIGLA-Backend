package com.sigla.sigla_backend.auth.application.auth.dto;

import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;

public record AuthResponse(
        String tokenType,
        String accessToken,
        UserResponse user) {

    public static AuthResponse bearer(String accessToken, UserResponse user) {
        return new AuthResponse("Bearer", accessToken, user);
    }
}
