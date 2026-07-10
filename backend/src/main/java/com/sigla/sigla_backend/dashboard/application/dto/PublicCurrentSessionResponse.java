package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.domain.model.TeacherAttendance;

public record PublicCurrentSessionResponse(
        UUID subjectId,
        String subject,
        UUID teacherId,
        String teacher,
        String teacherImageUrl,
        LocalTime startTime,
        LocalTime endTime,
        int totalStudents,
        int attendedStudentCount,
        SessionStatus sessionStatus,
        TeacherAttendance teacherAttendance) {
}
