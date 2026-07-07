package com.sigla.sigla_backend.laboratory.application.dto;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;

import java.time.Instant;
import java.util.UUID;

public record LaboratoryResponse(
        UUID id,
        UUID facultyId,
        UUID categoryId,
        String code,
        String name,
        int capacity,
        LaboratoryStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static LaboratoryResponse from(Laboratory laboratory) {
        return new LaboratoryResponse(
                laboratory.id().value(),
                laboratory.facultyId().value(),
                laboratory.categoryId().value(),
                laboratory.code().value(),
                laboratory.name().value(),
                laboratory.capacity(),
                laboratory.status(),
                laboratory.createdAt().value(),
                laboratory.updatedAt().value()
        );
    }
}
