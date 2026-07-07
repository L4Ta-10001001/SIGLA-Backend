package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.UUID;

public record IncidentTypeId(UUID value) {

    public IncidentTypeId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del tipo de incidencia es obligatorio");
        }
    }

    public static IncidentTypeId generate() {
        return new IncidentTypeId(UUID.randomUUID());
    }

    public static IncidentTypeId of(UUID value) {
        return new IncidentTypeId(value);
    }
}
