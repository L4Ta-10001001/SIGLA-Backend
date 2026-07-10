package com.sigla.sigla_backend.incident.domain.model;

import com.sigla.sigla_backend.incident.domain.exception.IncidentSolutionRequiredException;
import com.sigla.sigla_backend.incident.domain.exception.InvalidIncidentStatusTransitionException;
import com.sigla.sigla_backend.incident.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.incident.domain.valueobject.InstitutionalEmail;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentCode;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentDescription;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.incident.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;
import java.util.Optional;

public class Incident {

    private final IncidentId id;
    private LaboratoryId laboratoryId;
    private EquipmentId equipmentId;
    private WorkstationId workstationId;
    private IncidentTypeId typeId;
    private IncidentCode code;
    private final DomainTimestamp date;
    private IncidentDescription description;
    private IncidentSeverity severity;
    private IncidentPriority priority;
    private IncidentStatus status;
    private String solution;
    private InstitutionalEmail institutionalEmail;
    private IncidentReportKind reportKind;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Incident(IncidentId id, LaboratoryId laboratoryId, EquipmentId equipmentId, WorkstationId workstationId,
                     IncidentTypeId typeId, IncidentCode code, DomainTimestamp date, IncidentDescription description,
                     IncidentSeverity severity, IncidentPriority priority, IncidentStatus status, String solution,
                     InstitutionalEmail institutionalEmail, IncidentReportKind reportKind,
                     DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la incidencia es obligatorio");
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio de la incidencia es obligatorio");
        this.equipmentId = equipmentId;
        this.workstationId = workstationId;
        this.typeId = Objects.requireNonNull(typeId, "El tipo de la incidencia es obligatorio");
        this.code = Objects.requireNonNull(code, "El codigo de la incidencia es obligatorio");
        this.date = Objects.requireNonNull(date, "La fecha de la incidencia es obligatoria");
        this.description = Objects.requireNonNull(description, "La descripcion de la incidencia es obligatoria");
        this.severity = Objects.requireNonNull(severity, "La categoria de la incidencia es obligatoria");
        this.priority = Objects.requireNonNull(priority, "La prioridad de la incidencia es obligatoria");
        this.status = Objects.requireNonNull(status, "El estado de la incidencia es obligatorio");
        this.solution = solution;
        this.institutionalEmail = institutionalEmail;
        this.reportKind = reportKind == null ? IncidentReportKind.INCIDENT : reportKind;
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la incidencia es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la incidencia es obligatoria");
    }

    public static Incident create(LaboratoryId laboratoryId, EquipmentId equipmentId, WorkstationId workstationId,
                                  IncidentTypeId typeId, String code, String description,
                                  IncidentSeverity severity, IncidentPriority priority,
                                  InstitutionalEmail institutionalEmail, IncidentReportKind reportKind) {
        var now = DomainTimestamp.now();
        return new Incident(
                IncidentId.generate(),
                laboratoryId,
                equipmentId,
                workstationId,
                typeId,
                new IncidentCode(code),
                now,
                new IncidentDescription(description),
                severity,
                priority,
                IncidentStatus.OPEN,
                null,
                institutionalEmail,
                reportKind == null ? IncidentReportKind.INCIDENT : reportKind,
                now,
                now
        );
    }

    public static Incident restore(IncidentId id, LaboratoryId laboratoryId, EquipmentId equipmentId,
                                   WorkstationId workstationId, IncidentTypeId typeId, String code,
                                   DomainTimestamp date, String description, IncidentSeverity severity,
                                   IncidentPriority priority, IncidentStatus status, String solution,
                                   InstitutionalEmail institutionalEmail, IncidentReportKind reportKind,
                                   DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Incident(
                id,
                laboratoryId,
                equipmentId,
                workstationId,
                typeId,
                new IncidentCode(code),
                date,
                new IncidentDescription(description),
                severity,
                priority,
                status,
                solution,
                institutionalEmail,
                reportKind == null ? IncidentReportKind.INCIDENT : reportKind,
                createdAt,
                updatedAt
        );
    }

    public void update(LaboratoryId laboratoryId, EquipmentId equipmentId, WorkstationId workstationId,
                       IncidentTypeId typeId, String code, String description,
                       IncidentSeverity severity, IncidentPriority priority,
                       InstitutionalEmail institutionalEmail, IncidentReportKind reportKind) {
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio de la incidencia es obligatorio");
        this.equipmentId = equipmentId;
        this.workstationId = workstationId;
        this.typeId = Objects.requireNonNull(typeId, "El tipo de la incidencia es obligatorio");
        this.code = new IncidentCode(code);
        this.description = new IncidentDescription(description);
        this.severity = Objects.requireNonNull(severity, "La categoria de la incidencia es obligatoria");
        this.priority = Objects.requireNonNull(priority, "La prioridad de la incidencia es obligatoria");
        this.institutionalEmail = institutionalEmail;
        this.reportKind = reportKind == null ? IncidentReportKind.INCIDENT : reportKind;
        this.updatedAt = DomainTimestamp.now();
    }

    public void changeStatus(IncidentStatus newStatus, String solution) {
        Objects.requireNonNull(newStatus, "El nuevo estado de la incidencia es obligatorio");

        if (status == IncidentStatus.OPEN && newStatus == IncidentStatus.IN_PROGRESS) {
            this.status = newStatus;
            this.updatedAt = DomainTimestamp.now();
            return;
        }

        if (status == IncidentStatus.IN_PROGRESS && newStatus == IncidentStatus.RESOLVED) {
            if (solution == null || solution.isBlank()) {
                throw new IncidentSolutionRequiredException();
            }
            this.solution = solution.trim();
            this.status = newStatus;
            this.updatedAt = DomainTimestamp.now();
            return;
        }

        if (status == IncidentStatus.RESOLVED && newStatus == IncidentStatus.CLOSED) {
            this.status = newStatus;
            this.updatedAt = DomainTimestamp.now();
            return;
        }

        if (status == newStatus) {
            return;
        }

        throw new InvalidIncidentStatusTransitionException(status, newStatus);
    }

    public IncidentId id() { return id; }
    public LaboratoryId laboratoryId() { return laboratoryId; }
    public Optional<EquipmentId> equipmentId() { return Optional.ofNullable(equipmentId); }
    public Optional<WorkstationId> workstationId() { return Optional.ofNullable(workstationId); }
    public IncidentTypeId typeId() { return typeId; }
    public IncidentCode code() { return code; }
    public DomainTimestamp date() { return date; }
    public IncidentDescription description() { return description; }
    public IncidentSeverity severity() { return severity; }
    public IncidentPriority priority() { return priority; }
    public IncidentStatus status() { return status; }
    public Optional<String> solution() { return Optional.ofNullable(solution); }
    public Optional<InstitutionalEmail> institutionalEmail() { return Optional.ofNullable(institutionalEmail); }
    public IncidentReportKind reportKind() { return reportKind; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
