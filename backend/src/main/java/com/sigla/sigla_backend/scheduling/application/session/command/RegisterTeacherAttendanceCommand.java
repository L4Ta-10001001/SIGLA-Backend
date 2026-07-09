package com.sigla.sigla_backend.scheduling.application.session.command;

import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.TeacherAttendance;

public record RegisterTeacherAttendanceCommand(
        UUID id,
        TeacherAttendance teacherAttendance
) {
}
