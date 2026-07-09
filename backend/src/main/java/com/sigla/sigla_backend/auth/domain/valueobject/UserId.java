package com.sigla.sigla_backend.auth.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record UserId(UUID value) {

    public UserId {
        value = Objects.requireNonNull(value, "El identificador del usuario es obligatorio");
    }

    public static UserId newId() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId from(UUID value) {
        return new UserId(value);
    }
}
