package com.sigla.sigla_backend.academic.infrastructure.in.web.program;

import java.util.UUID;

import com.sigla.sigla_backend.academic.application.program.command.CreateAcademicProgramCommand;
import com.sigla.sigla_backend.academic.application.program.command.UpdateAcademicProgramCommand;

public final class AcademicProgramWebMapper {

    private AcademicProgramWebMapper() {
    }

    public static CreateAcademicProgramCommand toCommand(CreateAcademicProgramRequest request) {
        return new CreateAcademicProgramCommand(request.facultyId(), request.name());
    }

    public static UpdateAcademicProgramCommand toCommand(UUID id, UpdateAcademicProgramRequest request) {
        return new UpdateAcademicProgramCommand(id, request.facultyId(), request.name());
    }
}
