package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidenttype;

import com.sigla.sigla_backend.incident.domain.model.IncidentType;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class IncidentTypePersistenceMapper {

    private IncidentTypePersistenceMapper() {}

    public static IncidentTypeJpaEntity toJpaEntity(IncidentType incidentType) {
        return new IncidentTypeJpaEntity(
                incidentType.id().value(),
                incidentType.name().value(),
                incidentType.description().value(),
                incidentType.createdAt().value(),
                incidentType.updatedAt().value()
        );
    }

    public static IncidentType toDomain(IncidentTypeJpaEntity entity) {
        return IncidentType.restore(
                IncidentTypeId.of(entity.getId()),
                entity.getName(),
                entity.getDescription(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
