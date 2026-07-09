package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.Objects;

public record IncidentCode(String value) {

    public IncidentCode {
        value = Objects.requireNonNull(value, "El codigo de la incidencia es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El codigo de la incidencia es obligatorio");
        }
        if (value.length() > 30) {
            throw new IllegalArgumentException("El codigo de la incidencia no debe superar 30 caracteres");
        }
    }
}
