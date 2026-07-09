package com.sigla.sigla_backend.auth.infrastructure.in.web.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @NotBlank(message = "El nombre del usuario es obligatorio")
        @Size(max = 100, message = "El nombre del usuario no debe superar 100 caracteres")
        String firstName,

        @NotBlank(message = "El apellido del usuario es obligatorio")
        @Size(max = 100, message = "El apellido del usuario no debe superar 100 caracteres")
        String lastName,

        @NotBlank(message = "El correo del usuario es obligatorio")
        @Email(message = "El correo del usuario no tiene un formato valido")
        @Size(max = 150, message = "El correo del usuario no debe superar 150 caracteres")
        String email) {
}
