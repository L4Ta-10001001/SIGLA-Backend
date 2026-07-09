package com.sigla.sigla_backend.shared.domain.valueobject;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;

public record DomainTimestamp(Instant value) {

    public DomainTimestamp {
        value = Objects.requireNonNull(value, "La fecha y hora es obligatoria");
    }

    public static DomainTimestamp now() {
        return new DomainTimestamp(Instant.now());
    }

    public static DomainTimestamp from(Instant value) {
        return new DomainTimestamp(value);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        return value.atZone(Objects.requireNonNull(zoneId, "La zona horaria es obligatoria"));
    }
}
