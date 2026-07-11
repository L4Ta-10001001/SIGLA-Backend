package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategory;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class EquipmentCategoryPersistenceMapper {

    private EquipmentCategoryPersistenceMapper() {}

    public static EquipmentCategoryJpaEntity toJpaEntity(EquipmentCategory category) {
        return new EquipmentCategoryJpaEntity(
                category.id().value(),
                category.name().value(),
                category.description().value(),
                category.type(),
                category.supportsSoftware(),
                category.createdAt().value(),
                category.updatedAt().value()
        );
    }

    public static EquipmentCategory toDomain(EquipmentCategoryJpaEntity entity) {
        return EquipmentCategory.restore(
                EquipmentCategoryId.of(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                entity.getType(),
                entity.isSupportsSoftware(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
