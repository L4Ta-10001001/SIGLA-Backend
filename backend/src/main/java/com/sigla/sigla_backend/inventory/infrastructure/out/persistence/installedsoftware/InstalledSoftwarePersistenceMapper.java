package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.installedsoftware;

import com.sigla.sigla_backend.inventory.domain.model.InstalledSoftware;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class InstalledSoftwarePersistenceMapper {

    private InstalledSoftwarePersistenceMapper() {}

    public static InstalledSoftwareJpaEntity toJpaEntity(InstalledSoftware installedSoftware) {
        return new InstalledSoftwareJpaEntity(
                installedSoftware.id().value(),
                installedSoftware.equipmentId().value(),
                installedSoftware.name().value(),
                installedSoftware.version().value(),
                installedSoftware.createdAt().value(),
                installedSoftware.updatedAt().value()
        );
    }

    public static InstalledSoftware toDomain(InstalledSoftwareJpaEntity entity) {
        return InstalledSoftware.restore(
                InstalledSoftwareId.of(entity.getId()),
                EquipmentId.of(entity.getEquipmentId()),
                entity.getName(),
                entity.getVersion(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
