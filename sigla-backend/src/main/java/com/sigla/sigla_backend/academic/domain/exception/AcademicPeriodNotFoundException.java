package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class AcademicPeriodNotFoundException extends RuntimeException {

    public AcademicPeriodNotFoundException(UUID id) {
        super("No se encontro el periodo academico con id: " + id);
    }
}
