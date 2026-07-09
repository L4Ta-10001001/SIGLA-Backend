package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.LocalTime;
import java.util.UUID;

public record PublicNextSessionResponse(
        UUID subjectId,
        String subject,
        UUID teacherId,
        String teacher,
        String teacherImageUrl,
        LocalTime startTime,
        LocalTime endTime) {
}
