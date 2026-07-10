package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class LaboratoryPersistenceMapper {

    private LaboratoryPersistenceMapper() {}

    public static LaboratoryJpaEntity toJpaEntity(Laboratory laboratory) {
        return new LaboratoryJpaEntity(
                laboratory.id().value(),
                laboratory.facultyId().value(),
                laboratory.categoryId().value(),
                laboratory.code().value(),
                laboratory.name().value(),
                laboratory.capacity(),
                laboratory.status(),
                laboratory.buildingId().map(BuildingId::value).orElse(null),
                laboratory.floor().orElse(null),
                laboratory.locationDescription().orElse(null),
                laboratory.createdAt().value(),
                laboratory.updatedAt().value()
        );
    }

    public static Laboratory toDomain(LaboratoryJpaEntity entity) {
        var buildingId = entity.getBuildingId() == null ? null : BuildingId.of(entity.getBuildingId());
        return Laboratory.restore(
                LaboratoryId.of(entity.getId()),
                FacultyId.from(entity.getFacultyId()),
                LaboratoryCategoryId.of(entity.getCategoryId()),
                entity.getCode(),
                entity.getName(),
                entity.getCapacity(),
                entity.getStatus(),
                buildingId,
                entity.getFloor(),
                entity.getLocationDescription(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
