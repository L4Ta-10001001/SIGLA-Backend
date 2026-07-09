package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class AcademicPeriodNotValidException extends RuntimeException {

    public AcademicPeriodNotValidException(UUID academicPeriodId) {
        super("El periodo academico no existe: " + academicPeriodId);
    }
}
