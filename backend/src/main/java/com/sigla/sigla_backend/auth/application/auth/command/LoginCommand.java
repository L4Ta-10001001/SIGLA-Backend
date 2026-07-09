package com.sigla.sigla_backend.auth.application.auth.command;

public record LoginCommand(
        String email,
        String password) {
}
