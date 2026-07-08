package com.sigla.sigla_backend.auth.infrastructure.in.web.auth;

import com.sigla.sigla_backend.auth.application.auth.command.LoginCommand;
import com.sigla.sigla_backend.auth.application.auth.command.RegisterCommand;

public final class AuthWebMapper {

    private AuthWebMapper() {
    }

    public static LoginCommand toCommand(LoginRequest request) {
        return new LoginCommand(request.email(), request.password());
    }

    public static RegisterCommand toCommand(RegisterRequest request) {
        return new RegisterCommand(request.firstName(), request.lastName(), request.email(), request.password());
    }
}
