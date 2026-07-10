package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;
import java.util.Optional;

public class Laboratory {

    private final LaboratoryId id;
    private FacultyId facultyId;
    private LaboratoryCategoryId categoryId;
    private LaboratoryCode code;
    private LaboratoryName name;
    private int capacity;
    private LaboratoryStatus status;
    private BuildingId buildingId;
    private Integer floor;
    private String locationDescription;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Laboratory(LaboratoryId id, FacultyId facultyId, LaboratoryCategoryId categoryId,
                       LaboratoryCode code, LaboratoryName name, int capacity, LaboratoryStatus status,
                       BuildingId buildingId, Integer floor, String locationDescription,
                       DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        validateCapacity(capacity);
        validateFloor(floor);
        validateLocationDescription(locationDescription);
        this.id        = Objects.requireNonNull(id,        "El identificador del laboratorio es obligatorio");
        this.facultyId = Objects.requireNonNull(facultyId, "La facultad del laboratorio es obligatoria");
        this.categoryId = Objects.requireNonNull(categoryId, "La categoria del laboratorio es obligatoria");
        this.code      = Objects.requireNonNull(code,      "El codigo del laboratorio es obligatorio");
        this.name      = Objects.requireNonNull(name,      "El nombre del laboratorio es obligatorio");
        this.capacity  = capacity;
        this.status    = Objects.requireNonNull(status,    "El estado del laboratorio es obligatorio");
        this.buildingId = buildingId;
        this.floor = floor;
        this.locationDescription = locationDescription;
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del laboratorio es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del laboratorio es obligatoria");
    }

    public static Laboratory create(FacultyId facultyId, LaboratoryCategoryId categoryId,
                                    String code, String name, int capacity,
                                    BuildingId buildingId, Integer floor, String locationDescription) {
        var now = DomainTimestamp.now();
        return new Laboratory(
                LaboratoryId.generate(),
                facultyId,
                categoryId,
                new LaboratoryCode(code),
                new LaboratoryName(name),
                capacity,
                LaboratoryStatus.ACTIVE,
                buildingId,
                floor,
                locationDescription,
                now,
                now
        );
    }

    public static Laboratory restore(LaboratoryId id, FacultyId facultyId, LaboratoryCategoryId categoryId,
                                     String code, String name, int capacity,
                                     LaboratoryStatus status,
                                     BuildingId buildingId, Integer floor, String locationDescription,
                                     DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Laboratory(id, facultyId, categoryId, new LaboratoryCode(code), new LaboratoryName(name),
                capacity, status, buildingId, floor, locationDescription, createdAt, updatedAt);
    }

    public void update(FacultyId facultyId, LaboratoryCategoryId categoryId, String code, String name, int capacity,
                       BuildingId buildingId, Integer floor, String locationDescription) {
        validateCapacity(capacity);
        validateFloor(floor);
        validateLocationDescription(locationDescription);
        this.facultyId = Objects.requireNonNull(facultyId, "La facultad del laboratorio es obligatoria");
        this.categoryId = Objects.requireNonNull(categoryId, "La categoria del laboratorio es obligatoria");
        this.code      = new LaboratoryCode(code);
        this.name      = new LaboratoryName(name);
        this.capacity  = capacity;
        this.buildingId = buildingId;
        this.floor = floor;
        this.locationDescription = locationDescription;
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

    private void validateFloor(Integer floor) {
        if (floor != null && floor <= 0) {
            throw new IllegalArgumentException("El piso del laboratorio debe ser mayor que cero");
        }
    }

    private void validateLocationDescription(String locationDescription) {
        if (locationDescription != null && locationDescription.length() > 300) {
            throw new IllegalArgumentException("La referencia de ubicacion del laboratorio no debe superar 300 caracteres");
        }
    }

    public LaboratoryId id()           { return id; }
    public FacultyId facultyId()       { return facultyId; }
    public LaboratoryCategoryId categoryId() { return categoryId; }
    public LaboratoryCode code()       { return code; }
    public LaboratoryName name()       { return name; }
    public int capacity()              { return capacity; }
    public LaboratoryStatus status()   { return status; }
    public Optional<BuildingId> buildingId() { return Optional.ofNullable(buildingId); }
    public Optional<Integer> floor() { return Optional.ofNullable(floor); }
    public Optional<String> locationDescription() { return Optional.ofNullable(locationDescription); }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
