package com.sigla.sigla_backend.laboratory.application.building.dto;

import com.sigla.sigla_backend.laboratory.domain.model.Building;

import java.time.Instant;
import java.util.UUID;

public record BuildingResponse(
        UUID id,
        String name,
        String description,
        Integer totalFloors,
        Instant createdAt,
        Instant updatedAt
) {
    public static BuildingResponse from(Building building) {
        return new BuildingResponse(
                building.id().value(),
                building.name().value(),
                building.description().orElse(null),
                building.totalFloors().orElse(null),
                building.createdAt().value(),
                building.updatedAt().value()
        );
    }
}
