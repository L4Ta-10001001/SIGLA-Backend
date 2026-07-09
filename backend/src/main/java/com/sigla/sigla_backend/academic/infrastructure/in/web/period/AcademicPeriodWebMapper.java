package com.sigla.sigla_backend.academic.infrastructure.in.web.period;

import java.util.UUID;

import com.sigla.sigla_backend.academic.application.period.command.CreateAcademicPeriodCommand;
import com.sigla.sigla_backend.academic.application.period.command.UpdateAcademicPeriodCommand;

public final class AcademicPeriodWebMapper {

    private AcademicPeriodWebMapper() {
    }

    public static CreateAcademicPeriodCommand toCommand(CreateAcademicPeriodRequest request) {
        return new CreateAcademicPeriodCommand(
            request.name(),
            request.startDate(),
            request.endDate(),
            request.status()
        );
    }

    public static UpdateAcademicPeriodCommand toCommand(UUID id, UpdateAcademicPeriodRequest request) {
        return new UpdateAcademicPeriodCommand(
            id,
            request.name(),
            request.startDate(),
            request.endDate(),
            request.status()
        );
    }
}
