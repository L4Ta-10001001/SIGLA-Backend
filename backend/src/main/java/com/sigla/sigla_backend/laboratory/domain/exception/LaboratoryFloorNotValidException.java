package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryFloorNotValidException extends RuntimeException {
    public LaboratoryFloorNotValidException(int floor, int totalFloors) {
        super("El piso " + floor + " no es valido para un edificio de " + totalFloors + " piso(s)");
    }
}
