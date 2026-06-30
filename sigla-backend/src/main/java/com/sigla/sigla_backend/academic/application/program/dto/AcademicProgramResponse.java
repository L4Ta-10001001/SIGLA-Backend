package com.sigla.sigla_backend.academic.application.program.dto;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.AcademicProgram;

public record AcademicProgramResponse(
        UUID id,
        UUID facultyId,
        String name,
        Instant createdAt,
        Instant updatedAt) {

    public static AcademicProgramResponse from(AcademicProgram academicProgram) {
        return new AcademicProgramResponse(
            academicProgram.id().value(),
            academicProgram.facultyId().value(),
            academicProgram.name().value(),
            academicProgram.createdAt().value(),
            academicProgram.updatedAt().value()
        );
    }
}
