package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class Laboratory {

    private final LaboratoryId id;
    private FacultyId facultyId;
    private LaboratoryCode code;
    private LaboratoryName name;
    private LaboratoryType type;
    private int capacity;
    private LaboratoryStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Laboratory(LaboratoryId id, FacultyId facultyId, LaboratoryCode code, LaboratoryName name,
                       LaboratoryType type, int capacity, LaboratoryStatus status,
                       DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        validateCapacity(capacity);
        this.id        = Objects.requireNonNull(id,        "El identificador del laboratorio es obligatorio");
        this.facultyId = Objects.requireNonNull(facultyId, "La facultad del laboratorio es obligatoria");
        this.code      = Objects.requireNonNull(code,      "El codigo del laboratorio es obligatorio");
        this.name      = Objects.requireNonNull(name,      "El nombre del laboratorio es obligatorio");
        this.type      = Objects.requireNonNull(type,      "El tipo de laboratorio es obligatorio");
        this.capacity  = capacity;
        this.status    = Objects.requireNonNull(status,    "El estado del laboratorio es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del laboratorio es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del laboratorio es obligatoria");
    }

    public static Laboratory create(FacultyId facultyId, String code, String name, LaboratoryType type, int capacity) {
        var now = DomainTimestamp.now();
        return new Laboratory(
                LaboratoryId.generate(),
                facultyId,
                new LaboratoryCode(code),
                new LaboratoryName(name),
                type,
                capacity,
                LaboratoryStatus.ACTIVE,
                now,
                now
        );
    }

    public static Laboratory restore(LaboratoryId id, FacultyId facultyId, String code, String name,
                                     LaboratoryType type, int capacity,
                                     LaboratoryStatus status,
                                     DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Laboratory(id, facultyId, new LaboratoryCode(code), new LaboratoryName(name),
                type, capacity, status, createdAt, updatedAt);
    }

    public void update(FacultyId facultyId, String code, String name, LaboratoryType type, int capacity) {
        validateCapacity(capacity);
        this.facultyId = Objects.requireNonNull(facultyId, "La facultad del laboratorio es obligatoria");
        this.code      = new LaboratoryCode(code);
        this.name      = new LaboratoryName(name);
        this.type      = type;
        this.capacity  = capacity;
        this.updatedAt = DomainTimestamp.now();
    }

    public void activate()       { this.status = LaboratoryStatus.ACTIVE;      this.updatedAt = DomainTimestamp.now(); }
    public void setMaintenance() { this.status = LaboratoryStatus.UNDER_MAINTENANCE; this.updatedAt = DomainTimestamp.now(); }
    public void close()          { this.status = LaboratoryStatus.CLOSED;      this.updatedAt = DomainTimestamp.now(); }

    public boolean isActive() { return this.status == LaboratoryStatus.ACTIVE; }

    private void validateCapacity(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("La capacidad maxima del laboratorio debe ser mayor que cero");
    }

    public LaboratoryId id()           { return id; }
    public FacultyId facultyId()       { return facultyId; }
    public LaboratoryCode code()       { return code; }
    public LaboratoryName name()       { return name; }
    public LaboratoryType type()       { return type; }
    public int capacity()              { return capacity; }
    public LaboratoryStatus status()   { return status; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
