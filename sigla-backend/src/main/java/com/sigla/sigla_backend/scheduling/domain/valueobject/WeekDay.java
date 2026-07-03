package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.time.DayOfWeek;
import java.util.Locale;
import java.util.Objects;

public enum WeekDay {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY;

    public static WeekDay from(String value) {
        var normalizedValue = Objects.requireNonNull(value, "El dia de la semana es obligatorio")
            .trim()
            .toUpperCase(Locale.ROOT);

        try {
            return WeekDay.valueOf(normalizedValue);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("El dia de la semana debe ser MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY o SATURDAY");
        }
    }

    public DayOfWeek toDayOfWeek() {
        return switch (this) {
            case MONDAY -> DayOfWeek.MONDAY;
            case TUESDAY -> DayOfWeek.TUESDAY;
            case WEDNESDAY -> DayOfWeek.WEDNESDAY;
            case THURSDAY -> DayOfWeek.THURSDAY;
            case FRIDAY -> DayOfWeek.FRIDAY;
            case SATURDAY -> DayOfWeek.SATURDAY;
        };
    }
}
