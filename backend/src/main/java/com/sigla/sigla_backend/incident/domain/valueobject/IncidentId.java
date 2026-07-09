package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.UUID;

public record IncidentId(UUID value) {

    public IncidentId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador de la incidencia es obligatorio");
        }
    }

    public static IncidentId generate() {
        return new IncidentId(UUID.randomUUID());
    }

    public static IncidentId of(UUID value) {
        return new IncidentId(value);
    }
}
