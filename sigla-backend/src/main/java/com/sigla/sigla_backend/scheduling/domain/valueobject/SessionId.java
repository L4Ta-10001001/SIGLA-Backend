package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record SessionId(UUID value) {

    public SessionId {
        value = Objects.requireNonNull(value, "El identificador de la sesion es obligatorio");
    }

    public static SessionId newId() {
        return new SessionId(UUID.randomUUID());
    }

    public static SessionId from(UUID value) {
        return new SessionId(value);
    }
}
