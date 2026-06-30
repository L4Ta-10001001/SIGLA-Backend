package com.sigla.sigla_backend.auth.application.user.command;

import java.util.UUID;

public record UpdateUserCommand(
        UUID id,
        String firstName,
        String lastName,
        String email) {
}
