package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.UUID;

public record WorkstationId(UUID value) {

    public WorkstationId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del puesto de trabajo es obligatorio");
        }
    }

    public static WorkstationId of(UUID value) {
        return new WorkstationId(value);
    }
}
