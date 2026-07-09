package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;

public record Email(String value) {

    private static final int MAX_LENGTH = 150;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Email {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El correo del usuario es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El correo del usuario no debe superar " + MAX_LENGTH + " caracteres");
        }

        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("El correo del usuario no tiene un formato valido");
        }
    }

    public static Email of(String value) {
        return new Email(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El correo del usuario es obligatorio")
            .trim()
            .toLowerCase(Locale.ROOT);
    }
}
