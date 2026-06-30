package com.sigla.sigla_backend.auth.application.user.command;

import java.util.UUID;

public record ChangeUserRoleCommand(
        UUID id,
        String role) {
}
