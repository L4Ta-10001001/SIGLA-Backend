package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Objects;

public record FirstName(String value) {

    private static final int MAX_LENGTH = 100;

    public FirstName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del usuario es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El nombre del usuario no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static FirstName of(String value) {
        return new FirstName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El nombre del usuario es obligatorio").trim();
    }
}
