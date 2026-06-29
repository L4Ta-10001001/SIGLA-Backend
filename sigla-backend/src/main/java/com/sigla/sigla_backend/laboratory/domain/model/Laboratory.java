package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class Laboratory {

    private final LaboratoryId id;
    private LaboratoryCode code;
    private LaboratoryName name;
    private LaboratoryType type;
    private int capacity;
    private LaboratoryStatus status;
    private final DomainTimestamp timestamp;

    public Laboratory(LaboratoryId id, LaboratoryCode code, LaboratoryName name,
                      LaboratoryType type, int capacity, LaboratoryStatus status,
                      DomainTimestamp timestamp) {
        validateCapacity(capacity);
        this.id = id;
        this.code = code;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.status = status;
        this.timestamp = timestamp;
    }

    public void update(LaboratoryCode code, LaboratoryName name,
                       LaboratoryType type, int capacity) {
        validateCapacity(capacity);
        this.code = code;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }

    public void activate()     { this.status = LaboratoryStatus.ACTIVE; }
    public void setMaintenance() { this.status = LaboratoryStatus.MAINTENANCE; }
    public void close()        { this.status = LaboratoryStatus.CLOSED; }

    public boolean isActive() {
        return this.status == LaboratoryStatus.ACTIVE;
    }

    private void validateCapacity(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity must be greater than zero");
    }

    // Getters
    public LaboratoryId getId()         { return id; }
    public LaboratoryCode getCode()     { return code; }
    public LaboratoryName getName()     { return name; }
    public LaboratoryType getType()     { return type; }
    public int getCapacity()            { return capacity; }
    public LaboratoryStatus getStatus() { return status; }
    public DomainTimestamp getTimestamp() { return timestamp; }
}