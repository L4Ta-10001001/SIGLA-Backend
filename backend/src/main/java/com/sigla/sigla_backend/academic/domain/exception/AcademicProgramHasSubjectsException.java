package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class AcademicProgramHasSubjectsException extends RuntimeException {

    public AcademicProgramHasSubjectsException(UUID academicProgramId) {
        super("La carrera tiene materias asociadas y no puede eliminarse: " + academicProgramId);
    }
}
