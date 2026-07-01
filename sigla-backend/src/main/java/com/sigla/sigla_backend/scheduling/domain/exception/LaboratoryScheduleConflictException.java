package com.sigla.sigla_backend.scheduling.domain.exception;

public class LaboratoryScheduleConflictException extends RuntimeException {

    public LaboratoryScheduleConflictException() {
        super("Ya existe un horario base para el laboratorio en el mismo periodo, dia y rango horario");
    }
}
