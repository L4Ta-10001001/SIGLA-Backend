package com.sigla.sigla_backend.academic.application.period.command;

import java.time.LocalDate;
import java.util.UUID;

public record UpdateAcademicPeriodCommand(
        UUID id,
        String name,
        LocalDate startDate,
        LocalDate endDate,
        String status) {
}
