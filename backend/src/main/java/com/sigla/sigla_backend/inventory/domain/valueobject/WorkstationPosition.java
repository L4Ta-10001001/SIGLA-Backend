package com.sigla.sigla_backend.inventory.domain.valueobject;

public record WorkstationPosition(int rowNumber, int columnNumber) {

    public WorkstationPosition {
        if (rowNumber <= 0) {
            throw new IllegalArgumentException("La fila del puesto de trabajo debe ser mayor que cero");
        }
        if (columnNumber <= 0) {
            throw new IllegalArgumentException("La columna del puesto de trabajo debe ser mayor que cero");
        }
    }
}
