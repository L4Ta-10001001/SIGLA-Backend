package com.sigla.sigla_backend.scheduling.domain.exception;

public class TeacherScheduleConflictException extends RuntimeException {

    public TeacherScheduleConflictException() {
        super("Ya existe un horario base para el docente en el mismo periodo, dia y rango horario");
    }
}
