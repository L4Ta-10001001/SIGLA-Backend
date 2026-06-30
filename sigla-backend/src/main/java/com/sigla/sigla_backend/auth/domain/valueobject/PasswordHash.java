package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Objects;

public record PasswordHash(String value) {

    private static final int MAX_LENGTH = 255;

    public PasswordHash {
        value = Objects.requireNonNull(value, "La contrasena del usuario es obligatoria").trim();

        if (value.isBlank()) {
            throw new IllegalArgumentException("La contrasena del usuario es obligatoria");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("La contrasena del usuario no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static PasswordHash of(String value) {
        return new PasswordHash(value);
    }
}
