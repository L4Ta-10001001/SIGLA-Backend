package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryImageLimitExceededException extends RuntimeException {

    public LaboratoryImageLimitExceededException(String message) {
        super(message);
    }
}
