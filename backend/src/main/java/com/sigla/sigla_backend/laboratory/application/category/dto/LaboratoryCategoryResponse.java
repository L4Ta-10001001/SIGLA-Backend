package com.sigla.sigla_backend.laboratory.application.category.dto;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryCategory;

import java.time.Instant;
import java.util.UUID;

public record LaboratoryCategoryResponse(
        UUID id,
        String name,
        String description,
        Instant createdAt,
        Instant updatedAt
) {
    public static LaboratoryCategoryResponse from(LaboratoryCategory category) {
        return new LaboratoryCategoryResponse(
                category.id().value(),
                category.name().value(),
                category.description().value(),
                category.createdAt().value(),
                category.updatedAt().value()
        );
    }
}
