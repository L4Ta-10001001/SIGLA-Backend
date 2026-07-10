package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incident;

import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentReportKind;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "incidents")
public class IncidentJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Column(name = "equipment_id")
    private UUID equipmentId;

    @Column(name = "workstation_id")
    private UUID workstationId;

    @Column(name = "type_id", nullable = false)
    private UUID typeId;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "incident_date", nullable = false, updatable = false)
    private Instant date;

    @Column(nullable = false, length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IncidentSeverity severity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IncidentPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private IncidentStatus status;

    @Column(length = 2000)
    private String solution;

    @Column(name = "institutional_email", length = 160)
    private String institutionalEmail;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_kind", nullable = false, length = 20)
    private IncidentReportKind reportKind;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected IncidentJpaEntity() {}

    public IncidentJpaEntity(UUID id, UUID laboratoryId, UUID equipmentId, UUID workstationId, UUID typeId,
                             String code, Instant date, String description, IncidentSeverity severity,
                             IncidentPriority priority, IncidentStatus status, String solution,
                             String institutionalEmail, IncidentReportKind reportKind,
                             Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.laboratoryId = laboratoryId;
        this.equipmentId = equipmentId;
        this.workstationId = workstationId;
        this.typeId = typeId;
        this.code = code;
        this.date = date;
        this.description = description;
        this.severity = severity;
        this.priority = priority;
        this.status = status;
        this.solution = solution;
        this.institutionalEmail = institutionalEmail;
        this.reportKind = reportKind;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public UUID getLaboratoryId() { return laboratoryId; }
    public UUID getEquipmentId() { return equipmentId; }
    public UUID getWorkstationId() { return workstationId; }
    public UUID getTypeId() { return typeId; }
    public String getCode() { return code; }
    public Instant getDate() { return date; }
    public String getDescription() { return description; }
    public IncidentSeverity getSeverity() { return severity; }
    public IncidentPriority getPriority() { return priority; }
    public IncidentStatus getStatus() { return status; }
    public String getSolution() { return solution; }
    public String getInstitutionalEmail() { return institutionalEmail; }
    public IncidentReportKind getReportKind() { return reportKind; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
