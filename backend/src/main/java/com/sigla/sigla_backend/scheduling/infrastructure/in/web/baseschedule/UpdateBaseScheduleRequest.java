package com.sigla.sigla_backend.scheduling.infrastructure.in.web.baseschedule;

import java.time.LocalTime;
import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateBaseScheduleRequest(
        @NotNull(message = "El periodo academico del horario base es obligatorio")
        UUID academicPeriodId,

        @NotNull(message = "El docente del horario base es obligatorio")
        UUID teacherId,

        @NotNull(message = "La materia del horario base es obligatoria")
        UUID subjectId,

        @NotNull(message = "El laboratorio del horario base es obligatorio")
        UUID laboratoryId,

        @NotBlank(message = "El dia de la semana del horario base es obligatorio")
        String weekDay,

        @NotNull(message = "La hora de inicio del horario base es obligatoria")
        LocalTime startTime,

        @NotNull(message = "La hora de fin del horario base es obligatoria")
        LocalTime endTime,

        @Min(value = 0, message = "La cantidad de estudiantes registrados debe ser mayor o igual a cero")
        int registeredStudentCount) {
}
