package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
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

    @Column(nullable = false, unique = true, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaboratoryType type;

    @Column(nullable = false)
    private int capacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LaboratoryStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected LaboratoryJpaEntity() {}

    public LaboratoryJpaEntity(UUID id, UUID facultyId, String code, String name,
                                LaboratoryType type, int capacity,
                                LaboratoryStatus status,
                                Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.facultyId = facultyId;
        this.code = code;
        this.name = name;
        this.type = type;
        this.capacity = capacity;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId()                 { return id; }
    public UUID getFacultyId()          { return facultyId; }
    public String getCode()             { return code; }
    public String getName()             { return name; }
    public LaboratoryType getType()     { return type; }
    public int getCapacity()            { return capacity; }
    public LaboratoryStatus getStatus() { return status; }
    public Instant getCreatedAt()       { return createdAt; }
    public Instant getUpdatedAt()       { return updatedAt; }
}
