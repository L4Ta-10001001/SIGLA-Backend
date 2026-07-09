package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record GenerateSessionsFromBaseSchedulesRequest(
        @NotEmpty(message = "Debe seleccionar al menos un horario base")
        List<@NotNull(message = "El identificador del horario base es obligatorio") UUID> baseScheduleIds
) {
}
