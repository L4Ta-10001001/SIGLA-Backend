package com.sigla.sigla_backend.scheduling.infrastructure.in.web.baseschedule;

import java.util.UUID;

import com.sigla.sigla_backend.scheduling.application.baseschedule.command.CreateBaseScheduleCommand;
import com.sigla.sigla_backend.scheduling.application.baseschedule.command.UpdateBaseScheduleCommand;

public final class BaseScheduleWebMapper {

    private BaseScheduleWebMapper() {
    }

    public static CreateBaseScheduleCommand toCommand(CreateBaseScheduleRequest request) {
        return new CreateBaseScheduleCommand(
            request.academicPeriodId(),
            request.teacherId(),
            request.subjectId(),
            request.laboratoryId(),
            request.weekDay(),
            request.startTime(),
            request.endTime(),
            request.registeredStudentCount()
        );
    }

    public static UpdateBaseScheduleCommand toCommand(UUID id, UpdateBaseScheduleRequest request) {
        return new UpdateBaseScheduleCommand(
            id,
            request.academicPeriodId(),
            request.teacherId(),
            request.subjectId(),
            request.laboratoryId(),
            request.weekDay(),
            request.startTime(),
            request.endTime(),
            request.registeredStudentCount()
        );
    }
}
