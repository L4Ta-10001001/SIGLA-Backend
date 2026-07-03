package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import com.sigla.sigla_backend.scheduling.domain.model.TeacherAttendance;

import jakarta.validation.constraints.NotNull;

public record RegisterTeacherAttendanceRequest(
        @NotNull(message = "La asistencia docente de la sesion es obligatoria")
        TeacherAttendance teacherAttendance
) {
}
