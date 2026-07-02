package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryHasSchedulesException extends RuntimeException {
    public LaboratoryHasSchedulesException(String id) {
        super("Cannot delete laboratory with id: " + id + " because it has associated schedules or sessions");
    }
}