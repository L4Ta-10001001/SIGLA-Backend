package com.sigla.sigla_backend.academic.application.faculty.dto;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.Faculty;

public record FacultyResponse(
        UUID id,
        String name,
        Instant createdAt,
        Instant updatedAt) {

    public static FacultyResponse from(Faculty faculty) {
        return new FacultyResponse(
            faculty.id().value(),
            faculty.name().value(),
            faculty.createdAt().value(),
            faculty.updatedAt().value()
        );
    }
}
