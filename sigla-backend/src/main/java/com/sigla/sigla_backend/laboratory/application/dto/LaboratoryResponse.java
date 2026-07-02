package com.sigla.sigla_backend.laboratory.application.dto;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;

import java.time.Instant;
import java.util.UUID;

public record LaboratoryResponse(
        UUID id,
        UUID facultyId,
        String code,
        String name,
        LaboratoryType type,
        int capacity,
        LaboratoryStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static LaboratoryResponse from(Laboratory laboratory) {
        return new LaboratoryResponse(
                laboratory.id().value(),
                laboratory.facultyId().value(),
                laboratory.code().value(),
                laboratory.name().value(),
                laboratory.type(),
                laboratory.capacity(),
                laboratory.status(),
                laboratory.createdAt().value(),
                laboratory.updatedAt().value()
        );
    }
}
