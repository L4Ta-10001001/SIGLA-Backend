package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incident;

import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.incident.domain.valueobject.InstitutionalEmail;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.incident.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class IncidentPersistenceMapper {

    private IncidentPersistenceMapper() {}

    public static IncidentJpaEntity toJpaEntity(Incident incident) {
        return new IncidentJpaEntity(
                incident.id().value(),
                incident.laboratoryId().value(),
                incident.equipmentId().map(EquipmentId::value).orElse(null),
                incident.workstationId().map(WorkstationId::value).orElse(null),
                incident.typeId().value(),
                incident.code().value(),
                incident.date().value(),
                incident.description().value(),
                incident.severity(),
                incident.priority(),
                incident.status(),
                incident.solution().orElse(null),
                incident.institutionalEmail().map(InstitutionalEmail::value).orElse(null),
                incident.reportKind(),
                incident.createdAt().value(),
                incident.updatedAt().value()
        );
    }

    public static Incident toDomain(IncidentJpaEntity entity) {
        var equipmentId = entity.getEquipmentId() == null ? null : EquipmentId.of(entity.getEquipmentId());
        var workstationId = entity.getWorkstationId() == null ? null : WorkstationId.of(entity.getWorkstationId());
        var institutionalEmail = entity.getInstitutionalEmail() == null ? null : new InstitutionalEmail(entity.getInstitutionalEmail());

        return Incident.restore(
                IncidentId.of(entity.getId()),
                LaboratoryId.of(entity.getLaboratoryId()),
                equipmentId,
                workstationId,
                IncidentTypeId.of(entity.getTypeId()),
                entity.getCode(),
                DomainTimestamp.from(entity.getDate()),
                entity.getDescription(),
                entity.getSeverity(),
                entity.getPriority(),
                entity.getStatus(),
                entity.getSolution(),
                institutionalEmail,
                entity.getReportKind(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
