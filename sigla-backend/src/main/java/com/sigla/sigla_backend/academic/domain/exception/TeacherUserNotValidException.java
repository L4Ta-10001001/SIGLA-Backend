package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class TeacherUserNotValidException extends RuntimeException {

    public TeacherUserNotValidException(UUID id) {
        super("El usuario no existe, no esta habilitado o no tiene rol docente: " + id);
    }
}
