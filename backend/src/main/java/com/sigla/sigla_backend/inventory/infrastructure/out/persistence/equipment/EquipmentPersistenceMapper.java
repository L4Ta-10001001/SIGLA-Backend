package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment;

import com.sigla.sigla_backend.inventory.domain.model.Equipment;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class EquipmentPersistenceMapper {

    private EquipmentPersistenceMapper() {}

    public static EquipmentJpaEntity toJpaEntity(Equipment equipment) {
        return new EquipmentJpaEntity(
                equipment.id().value(),
                equipment.laboratoryId().value(),
                equipment.workstationId().map(WorkstationId::value).orElse(null),
                equipment.categoryId().value(),
                equipment.code().value(),
                equipment.name().value(),
                equipment.status(),
                equipment.createdAt().value(),
                equipment.updatedAt().value()
        );
    }

    public static Equipment toDomain(EquipmentJpaEntity entity) {
        var workstationId = entity.getWorkstationId() == null
                ? null
                : WorkstationId.of(entity.getWorkstationId());

        return Equipment.restore(
                EquipmentId.of(entity.getId()),
                LaboratoryId.of(entity.getLaboratoryId()),
                workstationId,
                EquipmentCategoryId.of(entity.getCategoryId()),
                entity.getCode(),
                entity.getName(),
                entity.getStatus(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
