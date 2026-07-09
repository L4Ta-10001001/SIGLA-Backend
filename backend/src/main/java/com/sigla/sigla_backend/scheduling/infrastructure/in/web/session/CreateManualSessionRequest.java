package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateManualSessionRequest(
        @NotNull(message = "El periodo academico de la sesion es obligatorio")
        UUID academicPeriodId,

        @NotNull(message = "El docente de la sesion es obligatorio")
        UUID teacherId,

        @NotNull(message = "La materia de la sesion es obligatoria")
        UUID subjectId,

        @NotNull(message = "El laboratorio de la sesion es obligatorio")
        UUID laboratoryId,

        @NotNull(message = "La fecha de la sesion es obligatoria")
        LocalDate date,

        @NotNull(message = "La hora de inicio de la sesion es obligatoria")
        LocalTime startTime,

        @NotNull(message = "La hora de fin de la sesion es obligatoria")
        LocalTime endTime,

        @Min(value = 0, message = "La cantidad de estudiantes registrados debe ser mayor o igual a cero")
        int registeredStudentCount,

        @Min(value = 0, message = "La cantidad de estudiantes asistentes debe ser mayor o igual a cero")
        int attendedStudentCount
) {
}
