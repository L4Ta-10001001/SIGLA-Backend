package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class LaboratoryPersistenceMapper {

    private LaboratoryPersistenceMapper() {}

    public static LaboratoryJpaEntity toJpaEntity(Laboratory laboratory) {
        return new LaboratoryJpaEntity(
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

    public static Laboratory toDomain(LaboratoryJpaEntity entity) {
        return Laboratory.restore(
                LaboratoryId.of(entity.getId()),
                FacultyId.from(entity.getFacultyId()),
                entity.getCode(),
                entity.getName(),
                entity.getType(),
                entity.getCapacity(),
                entity.getStatus(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
