package com.sigla.sigla_backend.auth.infrastructure.in.web.user;

import java.util.UUID;

import com.sigla.sigla_backend.auth.application.user.command.ChangeUserRoleCommand;
import com.sigla.sigla_backend.auth.application.user.command.CreateUserCommand;
import com.sigla.sigla_backend.auth.application.user.command.UpdateUserCommand;

public final class UserWebMapper {

    private UserWebMapper() {
    }

    public static CreateUserCommand toCommand(CreateUserRequest request) {
        return new CreateUserCommand(
            request.firstName(),
            request.lastName(),
            request.email(),
            request.password(),
            request.role(),
            request.enabled()
        );
    }

    public static UpdateUserCommand toCommand(UUID id, UpdateUserRequest request) {
        return new UpdateUserCommand(
            id,
            request.firstName(),
            request.lastName(),
            request.email()
        );
    }

    public static ChangeUserRoleCommand toCommand(UUID id, ChangeUserRoleRequest request) {
        return new ChangeUserRoleCommand(id, request.role());
    }
}
