package com.sigla.sigla_backend.scheduling.domain.valueobject;

public record StudentCount(int value) {

    public StudentCount {
        if (value < 0) {
            throw new IllegalArgumentException("El numero de estudiantes debe ser mayor o igual a cero");
        }
    }

    public static StudentCount from(int value) {
        return new StudentCount(value);
    }
}
