package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.time.LocalDate;
import java.util.Objects;

public record AcademicPeriodDateRange(LocalDate startDate, LocalDate endDate) {

    public AcademicPeriodDateRange {
        startDate = Objects.requireNonNull(startDate, "La fecha de inicio del periodo academico es obligatoria");
        endDate = Objects.requireNonNull(endDate, "La fecha de fin del periodo academico es obligatoria");

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }
    }

    public static AcademicPeriodDateRange of(LocalDate startDate, LocalDate endDate) {
        return new AcademicPeriodDateRange(startDate, endDate);
    }
}
