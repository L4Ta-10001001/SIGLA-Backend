package com.sigla.sigla_backend.scheduling.domain.exception;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

public class InvalidSessionStatusTransitionException extends RuntimeException {

    public InvalidSessionStatusTransitionException(SessionStatus currentStatus, SessionStatus newStatus) {
        super("No se puede cambiar la sesion de " + currentStatus + " a " + newStatus);
    }
}
