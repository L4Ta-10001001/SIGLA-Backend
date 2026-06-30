package com.sigla.sigla_backend.auth.application.user.command;

public record CreateUserCommand(
        String firstName,
        String lastName,
        String email,
        String password,
        String role,
        Boolean enabled) {
}
