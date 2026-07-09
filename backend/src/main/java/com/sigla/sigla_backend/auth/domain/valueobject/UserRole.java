package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Locale;
import java.util.Objects;

public enum UserRole {
    ADMIN,
    TEACHER;

    public static UserRole from(String value) {
        var normalizedValue = Objects.requireNonNull(value, "El rol del usuario es obligatorio")
            .trim()
            .toUpperCase(Locale.ROOT);

        try {
            return UserRole.valueOf(normalizedValue);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("El rol del usuario debe ser ADMIN o TEACHER");
        }
    }
}
