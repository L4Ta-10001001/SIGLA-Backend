package com.sigla.sigla_backend.inventory.domain.exception;

public class WorkstationPositionAlreadyOccupiedException extends RuntimeException {

    public WorkstationPositionAlreadyOccupiedException(int rowNumber, int columnNumber) {
        super("Ya existe un puesto de trabajo en la fila " + rowNumber + " y columna " + columnNumber);
    }
}
