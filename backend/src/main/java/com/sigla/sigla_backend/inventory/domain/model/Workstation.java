package com.sigla.sigla_backend.inventory.domain.model;

import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationPosition;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class Workstation {

    private final WorkstationId id;
    private LaboratoryId laboratoryId;
    private WorkstationCode code;
    private WorkstationPosition position;
    private WorkstationStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Workstation(WorkstationId id, LaboratoryId laboratoryId, WorkstationCode code,
                        WorkstationPosition position, WorkstationStatus status,
                        DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del puesto de trabajo es obligatorio");
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio del puesto de trabajo es obligatorio");
        this.code = Objects.requireNonNull(code, "El codigo del puesto de trabajo es obligatorio");
        this.position = Objects.requireNonNull(position, "La posicion del puesto de trabajo es obligatoria");
        this.status = Objects.requireNonNull(status, "El estado del puesto de trabajo es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del puesto de trabajo es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del puesto de trabajo es obligatoria");
    }

    public static Workstation create(LaboratoryId laboratoryId, String code, int rowNumber, int columnNumber) {
        var now = DomainTimestamp.now();
        return new Workstation(
                WorkstationId.generate(),
                laboratoryId,
                new WorkstationCode(code),
                new WorkstationPosition(rowNumber, columnNumber),
                WorkstationStatus.ACTIVE,
                now,
                now
        );
    }

    public static Workstation restore(WorkstationId id, LaboratoryId laboratoryId, String code,
                                      int rowNumber, int columnNumber, WorkstationStatus status,
                                      DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Workstation(
                id,
                laboratoryId,
                new WorkstationCode(code),
                new WorkstationPosition(rowNumber, columnNumber),
                status,
                createdAt,
                updatedAt
        );
    }

    public void update(LaboratoryId laboratoryId, String code, int rowNumber, int columnNumber) {
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio del puesto de trabajo es obligatorio");
        this.code = new WorkstationCode(code);
        this.position = new WorkstationPosition(rowNumber, columnNumber);
        this.updatedAt = DomainTimestamp.now();
    }

    public void changeStatus(WorkstationStatus status) {
        this.status = Objects.requireNonNull(status, "El estado del puesto de trabajo es obligatorio");
        this.updatedAt = DomainTimestamp.now();
    }

    public WorkstationId id() { return id; }
    public LaboratoryId laboratoryId() { return laboratoryId; }
    public WorkstationCode code() { return code; }
    public WorkstationPosition position() { return position; }
    public WorkstationStatus status() { return status; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
