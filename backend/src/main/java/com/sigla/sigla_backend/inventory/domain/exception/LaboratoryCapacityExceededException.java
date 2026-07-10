package com.sigla.sigla_backend.inventory.domain.exception;

public class LaboratoryCapacityExceededException extends RuntimeException {

    public LaboratoryCapacityExceededException(int capacity) {
        super("El laboratorio ya alcanzo su capacidad maxima de " + capacity + " puestos de trabajo");
    }
}
