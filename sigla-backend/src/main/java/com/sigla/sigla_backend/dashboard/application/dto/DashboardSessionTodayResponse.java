package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.domain.model.TeacherAttendance;

public record DashboardSessionTodayResponse(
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
        SessionStatus status,
        TeacherAttendance teacherAttendance,
        Instant createdAt,
        Instant updatedAt) {
}
