package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.time.LocalDate;
import java.util.Objects;

public record SessionDate(LocalDate value) {

    public SessionDate {
        value = Objects.requireNonNull(value, "La fecha de la sesion es obligatoria");
    }

    public static SessionDate from(LocalDate value) {
        return new SessionDate(value);
    }

    public WeekDay weekDay() {
        return switch (value.getDayOfWeek()) {
            case MONDAY -> WeekDay.MONDAY;
            case TUESDAY -> WeekDay.TUESDAY;
            case WEDNESDAY -> WeekDay.WEDNESDAY;
            case THURSDAY -> WeekDay.THURSDAY;
            case FRIDAY -> WeekDay.FRIDAY;
            case SATURDAY -> WeekDay.SATURDAY;
            case SUNDAY -> throw new IllegalArgumentException("No se pueden registrar sesiones en domingo");
        };
    }
}
