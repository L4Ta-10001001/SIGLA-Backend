package com.sigla.sigla_backend.scheduling.domain.exception;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

public class TeacherAttendanceNotAllowedForSessionStatusException extends RuntimeException {

    public TeacherAttendanceNotAllowedForSessionStatusException(SessionStatus status) {
        super("La asistencia docente solo puede registrarse en sesiones PROGRAMADA o EN_CURSO. Estado actual: " + status);
    }
}
