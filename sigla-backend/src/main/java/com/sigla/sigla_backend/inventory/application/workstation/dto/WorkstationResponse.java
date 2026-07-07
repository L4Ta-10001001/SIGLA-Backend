package com.sigla.sigla_backend.inventory.application.workstation.dto;

import com.sigla.sigla_backend.inventory.domain.model.Workstation;
import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;

import java.time.Instant;
import java.util.UUID;

public record WorkstationResponse(
        UUID id,
        UUID laboratoryId,
        String code,
        int rowNumber,
        int columnNumber,
        WorkstationStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static WorkstationResponse from(Workstation workstation) {
        return new WorkstationResponse(
                workstation.id().value(),
                workstation.laboratoryId().value(),
                workstation.code().value(),
                workstation.position().rowNumber(),
                workstation.position().columnNumber(),
                workstation.status(),
                workstation.createdAt().value(),
                workstation.updatedAt().value()
        );
    }
}
