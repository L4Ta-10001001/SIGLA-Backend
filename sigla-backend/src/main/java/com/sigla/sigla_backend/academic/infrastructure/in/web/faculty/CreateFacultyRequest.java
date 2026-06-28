package com.sigla.sigla_backend.academic.infrastructure.in.web.faculty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateFacultyRequest(
        @NotBlank(message = "El nombre de la facultad es obligatorio")
        @Size(max = 150, message = "El nombre de la facultad no debe superar 150 caracteres")
        String name) {
}
