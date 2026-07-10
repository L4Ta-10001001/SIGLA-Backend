package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.building;

import com.sigla.sigla_backend.laboratory.domain.model.Building;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class BuildingPersistenceMapper {

    private BuildingPersistenceMapper() {}

    public static BuildingJpaEntity toJpaEntity(Building building) {
        return new BuildingJpaEntity(
                building.id().value(),
                building.name().value(),
                building.description().orElse(null),
                building.totalFloors().orElse(null),
                building.createdAt().value(),
                building.updatedAt().value()
        );
    }

    public static Building toDomain(BuildingJpaEntity entity) {
        return Building.restore(
                BuildingId.of(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                entity.getTotalFloors(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
