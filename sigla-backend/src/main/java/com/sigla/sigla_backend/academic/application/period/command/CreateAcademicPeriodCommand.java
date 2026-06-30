package com.sigla.sigla_backend.academic.application.period.command;

import java.time.LocalDate;

public record CreateAcademicPeriodCommand(
        String name,
        LocalDate startDate,
        LocalDate endDate,
        String status) {
}
