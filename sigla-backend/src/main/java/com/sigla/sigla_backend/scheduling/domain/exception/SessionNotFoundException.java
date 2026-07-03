package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class SessionNotFoundException extends RuntimeException {

    public SessionNotFoundException(UUID id) {
        super("La sesion no existe: " + id);
    }
}
