package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation;

import com.sigla.sigla_backend.inventory.domain.model.Workstation;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class WorkstationPersistenceMapper {

    private WorkstationPersistenceMapper() {}

    public static WorkstationJpaEntity toJpaEntity(Workstation workstation) {
        return new WorkstationJpaEntity(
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

    public static Workstation toDomain(WorkstationJpaEntity entity) {
        return Workstation.restore(
                WorkstationId.of(entity.getId()),
                LaboratoryId.of(entity.getLaboratoryId()),
                entity.getCode(),
                entity.getRowNumber(),
                entity.getColumnNumber(),
                entity.getStatus(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
