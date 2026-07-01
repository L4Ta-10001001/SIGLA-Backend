package com.sigla.sigla_backend.academic.infrastructure.in.web.assignment;

import java.util.UUID;

import com.sigla.sigla_backend.academic.application.assignment.command.CreateTeacherSubjectAssignmentCommand;
import com.sigla.sigla_backend.academic.application.assignment.command.UpdateTeacherSubjectAssignmentCommand;

public final class TeacherSubjectAssignmentWebMapper {

    private TeacherSubjectAssignmentWebMapper() {
    }

    public static CreateTeacherSubjectAssignmentCommand toCommand(CreateTeacherSubjectAssignmentRequest request) {
        return new CreateTeacherSubjectAssignmentCommand(
            request.teacherId(),
            request.subjectId(),
            request.status()
        );
    }

    public static UpdateTeacherSubjectAssignmentCommand toCommand(UUID id, UpdateTeacherSubjectAssignmentRequest request) {
        return new UpdateTeacherSubjectAssignmentCommand(
            id,
            request.teacherId(),
            request.subjectId(),
            request.status()
        );
    }
}
