package com.sigla.sigla_backend.academic.application.assignment.command;

import java.util.UUID;

public record CreateTeacherSubjectAssignmentCommand(
        UUID teacherId,
        UUID subjectId,
        String status) {
}
