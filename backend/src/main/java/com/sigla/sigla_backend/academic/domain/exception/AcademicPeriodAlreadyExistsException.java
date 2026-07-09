package com.sigla.sigla_backend.academic.domain.exception;

public class AcademicPeriodAlreadyExistsException extends RuntimeException {

    public AcademicPeriodAlreadyExistsException(String name) {
        super("Ya existe un periodo academico con el nombre: " + name);
    }
}
