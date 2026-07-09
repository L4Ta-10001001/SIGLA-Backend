package com.sigla.sigla_backend.academic.infrastructure.in.web.subject;

import java.util.UUID;

import com.sigla.sigla_backend.academic.application.subject.command.CreateSubjectCommand;
import com.sigla.sigla_backend.academic.application.subject.command.UpdateSubjectCommand;

public final class SubjectWebMapper {

    private SubjectWebMapper() {
    }

    public static CreateSubjectCommand toCommand(CreateSubjectRequest request) {
        return new CreateSubjectCommand(
            request.academicProgramId(),
            request.name(),
            request.semester()
        );
    }

    public static UpdateSubjectCommand toCommand(UUID id, UpdateSubjectRequest request) {
        return new UpdateSubjectCommand(
            id,
            request.academicProgramId(),
            request.name(),
            request.semester()
        );
    }
}
