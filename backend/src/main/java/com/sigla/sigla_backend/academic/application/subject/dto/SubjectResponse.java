package com.sigla.sigla_backend.academic.application.subject.dto;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.Subject;

public record SubjectResponse(
        UUID id,
        UUID academicProgramId,
        String name,
        Integer semester,
        Instant createdAt,
        Instant updatedAt) {

    public static SubjectResponse from(Subject subject) {
        return new SubjectResponse(
            subject.id().value(),
            subject.academicProgramId().value(),
            subject.name().value(),
            subject.semester().value(),
            subject.createdAt().value(),
            subject.updatedAt().value()
        );
    }
}
