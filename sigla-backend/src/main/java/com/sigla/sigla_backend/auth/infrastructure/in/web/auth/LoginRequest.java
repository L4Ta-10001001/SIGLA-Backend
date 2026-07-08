package com.sigla.sigla_backend.auth.infrastructure.in.web.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "El correo del usuario es obligatorio")
        @Email(message = "El correo del usuario no tiene un formato valido")
        String email,

        @NotBlank(message = "La contrasena del usuario es obligatoria")
        String password) {
}
