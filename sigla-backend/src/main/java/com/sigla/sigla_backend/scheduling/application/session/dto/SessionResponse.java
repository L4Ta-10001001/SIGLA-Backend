package com.sigla.sigla_backend.scheduling.application.session.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.Session;

public record SessionResponse(
        UUID id,
        UUID baseScheduleId,
        UUID academicPeriodId,
        UUID teacherId,
        UUID subjectId,
        UUID laboratoryId,
        LocalDate date,
        LocalTime startTime,
        LocalTime endTime,
        int registeredStudentCount,
        int attendedStudentCount,
        String status,
        String teacherAttendance,
        Instant createdAt,
        Instant updatedAt
) {
    public static SessionResponse from(Session session) {
        return new SessionResponse(
                session.id().value(),
                session.baseScheduleId() == null ? null : session.baseScheduleId().value(),
                session.academicPeriodId().value(),
                session.teacherId().value(),
                session.subjectId().value(),
                session.laboratoryId().value(),
                session.sessionDate().value(),
                session.timeRange().startTime(),
                session.timeRange().endTime(),
                session.registeredStudentCount().value(),
                session.attendedStudentCount().value(),
                session.status().name(),
                session.teacherAttendance().name(),
                session.createdAt().value(),
                session.updatedAt().value()
        );
    }
}
