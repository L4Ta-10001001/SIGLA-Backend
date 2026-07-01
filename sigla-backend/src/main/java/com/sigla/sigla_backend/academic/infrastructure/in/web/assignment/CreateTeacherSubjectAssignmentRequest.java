package com.sigla.sigla_backend.academic.infrastructure.in.web.assignment;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTeacherSubjectAssignmentRequest(
        @NotNull(message = "El docente de la asignacion es obligatorio")
        UUID teacherId,

        @NotNull(message = "La materia de la asignacion es obligatoria")
        UUID subjectId,

        @NotBlank(message = "El estado de la asignacion docente-materia es obligatorio")
        String status) {
}
