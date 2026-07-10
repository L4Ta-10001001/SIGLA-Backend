package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.Objects;
import java.util.regex.Pattern;

public record InstitutionalEmail(String value) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public InstitutionalEmail {
        value = Objects.requireNonNull(value, "El correo institucional es obligatorio").trim().toLowerCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El correo institucional es obligatorio");
        }
        if (value.length() > 160) {
            throw new IllegalArgumentException("El correo institucional no debe superar 160 caracteres");
        }
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("El correo institucional no tiene un formato valido");
        }
    }
}
