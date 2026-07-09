package com.sigla.sigla_backend.scheduling.application.session.command;

import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

public record ChangeSessionStatusCommand(
        UUID id,
        SessionStatus status
) {
}
