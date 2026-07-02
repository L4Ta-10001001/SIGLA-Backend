package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class Laboratory {

    private final LaboratoryId id;
    private LaboratoryCode code;
    private LaboratoryName name;
    private LaboratoryType type;
    private int capacity;
    private LaboratoryStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Laboratory(LaboratoryId id, LaboratoryCode code, LaboratoryName name,
                       LaboratoryType type, int capacity, LaboratoryStatus status,
                       DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        validateCapacity(capacity);
        this.id        = Objects.requireNonNull(id,        "Laboratory id is required");
        this.code      = Objects.requireNonNull(code,      "Laboratory code is required");
        this.name      = Objects.requireNonNull(name,      "Laboratory name is required");
        this.type      = Objects.requireNonNull(type,      "Laboratory type is required");
        this.capacity  = capacity;
        this.status    = Objects.requireNonNull(status,    "Laboratory status is required");
        this.createdAt = Objects.requireNonNull(createdAt, "Laboratory createdAt is required");
        this.updatedAt = Objects.requireNonNull(updatedAt, "Laboratory updatedAt is required");
    }

    public static Laboratory create(String code, String name, LaboratoryType type, int capacity) {
        var now = DomainTimestamp.now();
        return new Laboratory(
                LaboratoryId.generate(),
                new LaboratoryCode(code),
                new LaboratoryName(name),
                type,
                capacity,
                LaboratoryStatus.ACTIVE,
                now,
                now
        );
    }

    public static Laboratory restore(LaboratoryId id, String code, String name,
                                     LaboratoryType type, int capacity,
                                     LaboratoryStatus status,
                                     DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Laboratory(id, new LaboratoryCode(code), new LaboratoryName(name),
                type, capacity, status, createdAt, updatedAt);
    }

    public void update(String code, String name, LaboratoryType type, int capacity) {
        validateCapacity(capacity);
        this.code      = new LaboratoryCode(code);
        this.name      = new LaboratoryName(name);
        this.type      = type;
        this.capacity  = capacity;
        this.updatedAt = DomainTimestamp.now();
    }

    public void activate()       { this.status = LaboratoryStatus.ACTIVE;      this.updatedAt = DomainTimestamp.now(); }
    public void setMaintenance() { this.status = LaboratoryStatus.MAINTENANCE; this.updatedAt = DomainTimestamp.now(); }
    public void close()          { this.status = LaboratoryStatus.CLOSED;      this.updatedAt = DomainTimestamp.now(); }

    public boolean isActive() { return this.status == LaboratoryStatus.ACTIVE; }

    private void validateCapacity(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity must be greater than zero");
    }

    public LaboratoryId id()           { return id; }
    public LaboratoryCode code()       { return code; }
    public LaboratoryName name()       { return name; }
    public LaboratoryType type()       { return type; }
    public int capacity()              { return capacity; }
    public LaboratoryStatus status()   { return status; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}