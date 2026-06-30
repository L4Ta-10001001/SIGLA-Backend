package com.sigla.sigla_backend.auth.infrastructure.in.web.user;

import jakarta.validation.constraints.NotBlank;

public record ChangeUserRoleRequest(
        @NotBlank(message = "El rol del usuario es obligatorio")
        String role) {
}
