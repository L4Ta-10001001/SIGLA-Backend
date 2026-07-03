package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import java.util.UUID;

import com.sigla.sigla_backend.scheduling.application.session.command.ChangeSessionStatusCommand;
import com.sigla.sigla_backend.scheduling.application.session.command.CreateManualSessionCommand;
import com.sigla.sigla_backend.scheduling.application.session.command.GenerateSessionsFromSelectedBaseSchedulesCommand;
import com.sigla.sigla_backend.scheduling.application.session.command.RegisterTeacherAttendanceCommand;
import com.sigla.sigla_backend.scheduling.application.session.command.UpdateSessionCommand;

public final class SessionWebMapper {

    private SessionWebMapper() {
    }

    public static CreateManualSessionCommand toCommand(CreateManualSessionRequest request) {
        return new CreateManualSessionCommand(
                request.academicPeriodId(),
                request.teacherId(),
                request.subjectId(),
                request.laboratoryId(),
                request.date(),
                request.startTime(),
                request.endTime(),
                request.registeredStudentCount(),
                request.attendedStudentCount()
        );
    }

    public static UpdateSessionCommand toCommand(UUID id, UpdateSessionRequest request) {
        return new UpdateSessionCommand(
                id,
                request.academicPeriodId(),
                request.teacherId(),
                request.subjectId(),
                request.laboratoryId(),
                request.date(),
                request.startTime(),
                request.endTime(),
                request.registeredStudentCount(),
                request.attendedStudentCount()
        );
    }

    public static ChangeSessionStatusCommand toCommand(UUID id, ChangeSessionStatusRequest request) {
        return new ChangeSessionStatusCommand(id, request.status());
    }

    public static GenerateSessionsFromSelectedBaseSchedulesCommand toCommand(
            UUID academicPeriodId,
            GenerateSessionsFromBaseSchedulesRequest request) {
        return new GenerateSessionsFromSelectedBaseSchedulesCommand(academicPeriodId, request.baseScheduleIds());
    }

    public static RegisterTeacherAttendanceCommand toCommand(UUID id, RegisterTeacherAttendanceRequest request) {
        return new RegisterTeacherAttendanceCommand(id, request.teacherAttendance());
    }
}
