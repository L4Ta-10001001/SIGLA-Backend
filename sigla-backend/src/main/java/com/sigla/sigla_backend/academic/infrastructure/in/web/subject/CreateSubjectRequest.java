package com.sigla.sigla_backend.academic.infrastructure.in.web.subject;

import java.util.UUID;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateSubjectRequest(
        @NotNull(message = "La carrera de la materia es obligatoria")
        UUID academicProgramId,

        @NotBlank(message = "El nombre de la materia es obligatorio")
        @Size(max = 150, message = "El nombre de la materia no debe superar 150 caracteres")
        String name,

        @NotNull(message = "El semestre de la materia es obligatorio")
        @Min(value = 1, message = "El semestre de la materia debe ser mayor o igual a 1")
        @Max(value = 12, message = "El semestre de la materia debe ser menor o igual a 12")
        Integer semester) {
}
