package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.category;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryCategory;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class LaboratoryCategoryPersistenceMapper {

    private LaboratoryCategoryPersistenceMapper() {}

    public static LaboratoryCategoryJpaEntity toJpaEntity(LaboratoryCategory category) {
        return new LaboratoryCategoryJpaEntity(
                category.id().value(),
                category.name().value(),
                category.description().value(),
                category.createdAt().value(),
                category.updatedAt().value()
        );
    }

    public static LaboratoryCategory toDomain(LaboratoryCategoryJpaEntity entity) {
        return LaboratoryCategory.restore(
                LaboratoryCategoryId.of(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
