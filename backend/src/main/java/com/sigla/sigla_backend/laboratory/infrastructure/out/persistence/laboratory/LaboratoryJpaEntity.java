package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "laboratories")
public class LaboratoryJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "faculty_id", nullable = false)
    private UUID facultyId;

    @Column(name = "category_id", nullable = false)
    private UUID categoryId;

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private int capacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaboratoryStatus status;

    @Column(name = "building_id")
    private UUID buildingId;

    @Column
    private Integer floor;

    @Column(name = "location_description", length = 300)
    private String locationDescription;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected LaboratoryJpaEntity() {}

    public LaboratoryJpaEntity(UUID id, UUID facultyId, UUID categoryId, String code, String name,
                                int capacity,
                                LaboratoryStatus status,
                                UUID buildingId, Integer floor, String locationDescription,
                                Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.facultyId = facultyId;
        this.categoryId = categoryId;
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.status = status;
        this.buildingId = buildingId;
        this.floor = floor;
        this.locationDescription = locationDescription;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId()                 { return id; }
    public UUID getFacultyId()          { return facultyId; }
    public UUID getCategoryId()         { return categoryId; }
    public String getCode()             { return code; }
    public String getName()             { return name; }
    public int getCapacity()            { return capacity; }
    public LaboratoryStatus getStatus() { return status; }
    public UUID getBuildingId()         { return buildingId; }
    public Integer getFloor()           { return floor; }
    public String getLocationDescription() { return locationDescription; }
    public Instant getCreatedAt()       { return createdAt; }
    public Instant getUpdatedAt()       { return updatedAt; }
}
