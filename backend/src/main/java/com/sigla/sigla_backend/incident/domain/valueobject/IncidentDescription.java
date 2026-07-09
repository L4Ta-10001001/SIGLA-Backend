package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.Objects;

public record IncidentDescription(String value) {

    public IncidentDescription {
        value = Objects.requireNonNull(value, "La descripcion de la incidencia es obligatoria").trim();
        if (value.isBlank()) {
            throw new IllegalArgumentException("La descripcion de la incidencia es obligatoria");
        }
        if (value.length() > 2000) {
            throw new IllegalArgumentException("La descripcion de la incidencia no debe superar 2000 caracteres");
        }
    }
}
