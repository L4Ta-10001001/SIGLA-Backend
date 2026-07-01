package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class BaseScheduleNotFoundException extends RuntimeException {

    public BaseScheduleNotFoundException(UUID id) {
        super("No se encontro el horario base con id: " + id);
    }
}
