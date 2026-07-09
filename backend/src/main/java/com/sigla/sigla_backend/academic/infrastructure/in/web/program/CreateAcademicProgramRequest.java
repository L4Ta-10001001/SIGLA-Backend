package com.sigla.sigla_backend.academic.infrastructure.in.web.program;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateAcademicProgramRequest(
        @NotNull(message = "La facultad de la carrera es obligatoria")
        UUID facultyId,

        @NotBlank(message = "El nombre de la carrera es obligatorio")
        @Size(max = 150, message = "El nombre de la carrera no debe superar 150 caracteres")
        String name) {
}
