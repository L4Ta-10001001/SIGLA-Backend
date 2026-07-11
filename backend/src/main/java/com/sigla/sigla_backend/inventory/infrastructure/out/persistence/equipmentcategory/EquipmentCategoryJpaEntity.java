package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "equipment_categories")
public class EquipmentCategoryJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EquipmentCategoryType type;

    @Column(name = "supports_software", nullable = false)
    private boolean supportsSoftware;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected EquipmentCategoryJpaEntity() {}

    public EquipmentCategoryJpaEntity(UUID id, String name, String description, EquipmentCategoryType type,
                                      boolean supportsSoftware, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.supportsSoftware = supportsSoftware;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public EquipmentCategoryType getType() { return type; }
    public boolean isSupportsSoftware() { return supportsSoftware; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
