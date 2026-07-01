package com.sigla.sigla_backend.academic.application.assignment.dto;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.TeacherSubjectAssignment;

public record TeacherSubjectAssignmentResponse(
        UUID id,
        UUID teacherId,
        UUID subjectId,
        String status,
        Instant createdAt,
        Instant updatedAt) {

    public static TeacherSubjectAssignmentResponse from(TeacherSubjectAssignment assignment) {
        return new TeacherSubjectAssignmentResponse(
            assignment.id().value(),
            assignment.teacherId().value(),
            assignment.subjectId().value(),
            assignment.status().name(),
            assignment.createdAt().value(),
            assignment.updatedAt().value()
        );
    }
}
