package com.sigla.sigla_backend.academic.application.period.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.AcademicPeriod;

public record AcademicPeriodResponse(
        UUID id,
        String name,
        LocalDate startDate,
        LocalDate endDate,
        String status,
        Instant createdAt,
        Instant updatedAt) {

    public static AcademicPeriodResponse from(AcademicPeriod academicPeriod) {
        return new AcademicPeriodResponse(
            academicPeriod.id().value(),
            academicPeriod.name().value(),
            academicPeriod.startDate(),
            academicPeriod.endDate(),
            academicPeriod.status().name(),
            academicPeriod.createdAt().value(),
            academicPeriod.updatedAt().value()
        );
    }
}
