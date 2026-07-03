package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

import jakarta.validation.constraints.NotNull;

public record ChangeSessionStatusRequest(
        @NotNull(message = "El estado de la sesion es obligatorio")
        SessionStatus status
) {
}
