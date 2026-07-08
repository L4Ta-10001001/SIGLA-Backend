package com.sigla.sigla_backend.auth.domain.exception;

public class UserDisabledException extends RuntimeException {

    public UserDisabledException() {
        super("El usuario se encuentra deshabilitado");
    }
}
