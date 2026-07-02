package com.sigla.sigla_backend.laboratory.domain.exception;

import java.util.UUID;

public class FacultyNotValidException extends RuntimeException {

    public FacultyNotValidException(UUID facultyId) {
        super("La facultad asociada al laboratorio no existe: " + facultyId);
    }
}
