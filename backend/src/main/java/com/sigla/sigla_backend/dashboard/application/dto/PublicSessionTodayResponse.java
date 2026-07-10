package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

public record PublicSessionTodayResponse(
        UUID id,
        UUID subjectId,
        UUID laboratoryId,
        UUID teacherId,
        String subject,
        String teacher,
        String teacherImageUrl,
        String laboratory,
        String labCode,
        Integer laboratoryCapacity,
        LocalTime startTime,
        LocalTime endTime,
        int totalStudents,
        SessionStatus status) {
}
