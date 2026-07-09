package com.sigla.sigla_backend.academic.domain.valueobject;

public record Semester(Integer value) {

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 12;

    public Semester {
        if (value == null) {
            throw new IllegalArgumentException("El semestre de la materia es obligatorio");
        }

        if (value < MIN_VALUE || value > MAX_VALUE) {
            throw new IllegalArgumentException("El semestre de la materia debe estar entre 1 y 12");
        }
    }

    public static Semester of(Integer value) {
        return new Semester(value);
    }
}
