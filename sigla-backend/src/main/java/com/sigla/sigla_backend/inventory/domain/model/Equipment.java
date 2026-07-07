package com.sigla.sigla_backend.inventory.domain.model;

import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentName;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;
import java.util.Optional;

public class Equipment {

    private final EquipmentId id;
    private LaboratoryId laboratoryId;
    private WorkstationId workstationId;
    private EquipmentCategoryId categoryId;
    private EquipmentCode code;
    private EquipmentName name;
    private EquipmentStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Equipment(EquipmentId id, LaboratoryId laboratoryId, WorkstationId workstationId,
                      EquipmentCategoryId categoryId, EquipmentCode code, EquipmentName name, EquipmentStatus status,
                      DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del equipo es obligatorio");
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio del equipo es obligatorio");
        this.workstationId = workstationId;
        this.categoryId = Objects.requireNonNull(categoryId, "La categoria del equipo es obligatoria");
        this.code = Objects.requireNonNull(code, "El codigo del equipo es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre del equipo es obligatorio");
        this.status = Objects.requireNonNull(status, "El estado del equipo es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del equipo es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del equipo es obligatoria");
    }

    public static Equipment create(LaboratoryId laboratoryId, WorkstationId workstationId,
                                   EquipmentCategoryId categoryId, String code, String name) {
        var now = DomainTimestamp.now();
        return new Equipment(
                EquipmentId.generate(),
                laboratoryId,
                workstationId,
                categoryId,
                new EquipmentCode(code),
                new EquipmentName(name),
                EquipmentStatus.ACTIVE,
                now,
                now
        );
    }

    public static Equipment restore(EquipmentId id, LaboratoryId laboratoryId, WorkstationId workstationId,
                                    EquipmentCategoryId categoryId, String code, String name, EquipmentStatus status,
                                    DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Equipment(
                id,
                laboratoryId,
                workstationId,
                categoryId,
                new EquipmentCode(code),
                new EquipmentName(name),
                status,
                createdAt,
                updatedAt
        );
    }

    public void update(LaboratoryId laboratoryId, WorkstationId workstationId, EquipmentCategoryId categoryId,
                       String code, String name) {
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio del equipo es obligatorio");
        this.workstationId = workstationId;
        this.categoryId = Objects.requireNonNull(categoryId, "La categoria del equipo es obligatoria");
        this.code = new EquipmentCode(code);
        this.name = new EquipmentName(name);
        this.updatedAt = DomainTimestamp.now();
    }

    public void changeStatus(EquipmentStatus status) {
        this.status = Objects.requireNonNull(status, "El estado del equipo es obligatorio");
        this.updatedAt = DomainTimestamp.now();
    }

    public EquipmentId id() { return id; }
    public LaboratoryId laboratoryId() { return laboratoryId; }
    public Optional<WorkstationId> workstationId() { return Optional.ofNullable(workstationId); }
    public EquipmentCategoryId categoryId() { return categoryId; }
    public EquipmentCode code() { return code; }
    public EquipmentName name() { return name; }
    public EquipmentStatus status() { return status; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
