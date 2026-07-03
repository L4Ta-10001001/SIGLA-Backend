package com.sigla.sigla_backend.scheduling.application.session.command;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record UpdateSessionCommand(
        UUID id,
        UUID academicPeriodId,
        UUID teacherId,
        UUID subjectId,
        UUID laboratoryId,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime,
        int registeredStudentCount,
        int attendedStudentCount
) {
}
