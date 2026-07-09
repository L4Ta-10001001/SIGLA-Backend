package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class FacultyHasProgramsException extends RuntimeException {

    public FacultyHasProgramsException(UUID facultyId) {
        super("La facultad tiene carreras asociadas y no puede eliminarse: " + facultyId);
    }
}
