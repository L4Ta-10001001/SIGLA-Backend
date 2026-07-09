package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class AcademicProgramNotFoundException extends RuntimeException {

    public AcademicProgramNotFoundException(UUID academicProgramId) {
        super("No se encontro la carrera: " + academicProgramId);
    }
}
