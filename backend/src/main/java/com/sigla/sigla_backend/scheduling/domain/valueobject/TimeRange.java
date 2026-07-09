package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.time.LocalTime;
import java.util.Objects;

public record TimeRange(LocalTime startTime, LocalTime endTime) {

    public TimeRange {
        startTime = Objects.requireNonNull(startTime, "La hora de inicio es obligatoria");
        endTime = Objects.requireNonNull(endTime, "La hora de fin es obligatoria");

        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la hora de inicio");
        }
    }

    public static TimeRange of(LocalTime startTime, LocalTime endTime) {
        return new TimeRange(startTime, endTime);
    }

    public boolean overlaps(TimeRange other) {
        Objects.requireNonNull(other, "El rango horario a comparar es obligatorio");
        return startTime.isBefore(other.endTime()) && endTime.isAfter(other.startTime());
    }
}
