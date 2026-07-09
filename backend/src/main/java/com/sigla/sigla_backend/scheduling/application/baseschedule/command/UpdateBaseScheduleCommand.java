package com.sigla.sigla_backend.scheduling.application.baseschedule.command;

import java.time.LocalTime;
import java.util.UUID;

public record UpdateBaseScheduleCommand(
        UUID id,
        UUID academicPeriodId,
        UUID teacherId,
        UUID subjectId,
        UUID laboratoryId,
        String weekDay,
        LocalTime startTime,
        LocalTime endTime,
        int registeredStudentCount) {
}
