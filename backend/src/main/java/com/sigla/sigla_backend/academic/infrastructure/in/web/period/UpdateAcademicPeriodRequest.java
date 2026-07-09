package com.sigla.sigla_backend.academic.infrastructure.in.web.period;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateAcademicPeriodRequest(
        @NotBlank(message = "El nombre del periodo academico es obligatorio")
        @Size(max = 120, message = "El nombre del periodo academico no debe superar 120 caracteres")
        String name,

        @NotNull(message = "La fecha de inicio del periodo academico es obligatoria")
        LocalDate startDate,

        @NotNull(message = "La fecha de fin del periodo academico es obligatoria")
        LocalDate endDate,

        @NotBlank(message = "El estado del periodo academico es obligatorio")
        String status) {
}
