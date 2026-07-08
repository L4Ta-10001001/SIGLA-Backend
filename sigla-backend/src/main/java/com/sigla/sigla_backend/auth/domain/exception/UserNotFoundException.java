package com.sigla.sigla_backend.auth.domain.exception;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(UUID id) {
        super("No se encontro el usuario con id: " + id);
    }

    public UserNotFoundException(String email) {
        super("No se encontro el usuario con correo: " + email);
    }
}
