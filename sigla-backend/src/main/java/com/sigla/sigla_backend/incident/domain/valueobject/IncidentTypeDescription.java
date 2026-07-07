package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.Objects;

public record IncidentTypeDescription(String value) {

    public IncidentTypeDescription {
        value = Objects.requireNonNull(value, "La descripcion del tipo de incidencia es obligatoria").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("La descripcion del tipo de incidencia es obligatoria");
        }
        if (value.length() > 255) {
            throw new IllegalArgumentException("La descripcion del tipo de incidencia no debe superar 255 caracteres");
        }
    }
}
