package com.sigla.sigla_backend.scheduling.application.session.command;

import java.util.List;
import java.util.UUID;

public record GenerateSessionsFromSelectedBaseSchedulesCommand(
        UUID academicPeriodId,
        List<UUID> baseScheduleIds
) {
}
