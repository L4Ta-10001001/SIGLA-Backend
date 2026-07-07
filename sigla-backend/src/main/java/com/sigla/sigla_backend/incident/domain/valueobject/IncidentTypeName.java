package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.Objects;

public record IncidentTypeName(String value) {

    public IncidentTypeName {
        value = Objects.requireNonNull(value, "El nombre del tipo de incidencia es obligatorio").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del tipo de incidencia es obligatorio");
        }
        if (value.length() > 100) {
            throw new IllegalArgumentException("El nombre del tipo de incidencia no debe superar 100 caracteres");
        }
    }
}
