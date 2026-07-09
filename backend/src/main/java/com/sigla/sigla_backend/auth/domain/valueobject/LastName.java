package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Objects;

public record LastName(String value) {

    private static final int MAX_LENGTH = 100;

    public LastName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El apellido del usuario es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El apellido del usuario no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static LastName of(String value) {
        return new LastName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El apellido del usuario es obligatorio").trim();
    }
}
