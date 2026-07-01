package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record BaseScheduleId(UUID value) {

    public BaseScheduleId {
        value = Objects.requireNonNull(value, "El identificador del horario base es obligatorio");
    }

    public static BaseScheduleId newId() {
        return new BaseScheduleId(UUID.randomUUID());
    }

    public static BaseScheduleId from(UUID value) {
        return new BaseScheduleId(value);
    }
}
