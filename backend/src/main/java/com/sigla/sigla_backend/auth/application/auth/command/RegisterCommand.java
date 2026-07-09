package com.sigla.sigla_backend.auth.application.auth.command;

public record RegisterCommand(
        String firstName,
        String lastName,
        String email,
        String password) {
}
