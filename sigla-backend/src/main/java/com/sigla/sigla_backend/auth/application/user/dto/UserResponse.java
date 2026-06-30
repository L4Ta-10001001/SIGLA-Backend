package com.sigla.sigla_backend.auth.application.user.dto;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.auth.domain.model.User;

public record UserResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String role,
        boolean enabled,
        Instant createdAt,
        Instant updatedAt) {

    public static UserResponse from(User user) {
        return new UserResponse(
            user.id().value(),
            user.firstName().value(),
            user.lastName().value(),
            user.email().value(),
            user.role().name(),
            user.enabled(),
            user.createdAt().value(),
            user.updatedAt().value()
        );
    }
}
