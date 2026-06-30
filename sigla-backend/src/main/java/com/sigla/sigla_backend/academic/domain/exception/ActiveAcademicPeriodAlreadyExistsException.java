package com.sigla.sigla_backend.academic.domain.exception;

public class ActiveAcademicPeriodAlreadyExistsException extends RuntimeException {

    public ActiveAcademicPeriodAlreadyExistsException() {
        super("Ya existe un periodo academico activo");
    }
}
