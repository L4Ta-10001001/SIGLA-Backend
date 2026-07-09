package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "equipment")
public class EquipmentJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Column(name = "workstation_id", unique = true)
    private UUID workstationId;

    @Column(name = "category_id", nullable = false)
    private UUID categoryId;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EquipmentStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected EquipmentJpaEntity() {}

    public EquipmentJpaEntity(UUID id, UUID laboratoryId, UUID workstationId, UUID categoryId, String code,
                              String name, EquipmentStatus status, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.laboratoryId = laboratoryId;
        this.workstationId = workstationId;
        this.categoryId = categoryId;
        this.code = code;
        this.name = name;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public UUID getLaboratoryId() { return laboratoryId; }
    public UUID getWorkstationId() { return workstationId; }
    public UUID getCategoryId() { return categoryId; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public EquipmentStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
