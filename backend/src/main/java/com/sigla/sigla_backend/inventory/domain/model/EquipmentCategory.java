package com.sigla.sigla_backend.inventory.domain.model;

import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryDescription;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class EquipmentCategory {

    private final EquipmentCategoryId id;
    private EquipmentCategoryName name;
    private EquipmentCategoryDescription description;
    private EquipmentCategoryType type;
    private boolean supportsSoftware;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private EquipmentCategory(EquipmentCategoryId id, EquipmentCategoryName name,
                              EquipmentCategoryDescription description, EquipmentCategoryType type,
                              boolean supportsSoftware,
                              DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la categoria de equipo es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre de la categoria de equipo es obligatorio");
        this.description = Objects.requireNonNull(description, "La descripcion de la categoria de equipo es obligatoria");
        this.type = Objects.requireNonNull(type, "El tipo de la categoria de equipo es obligatorio");
        this.supportsSoftware = supportsSoftware;
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la categoria de equipo es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la categoria de equipo es obligatoria");
    }

    public static EquipmentCategory create(String name, String description, EquipmentCategoryType type,
                                           boolean supportsSoftware) {
        var now = DomainTimestamp.now();
        return new EquipmentCategory(
                EquipmentCategoryId.generate(),
                new EquipmentCategoryName(name),
                new EquipmentCategoryDescription(description),
                type,
                supportsSoftware,
                now,
                now
        );
    }

    public static EquipmentCategory restore(EquipmentCategoryId id, String name, String description,
                                            EquipmentCategoryType type, boolean supportsSoftware,
                                            DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new EquipmentCategory(
                id,
                new EquipmentCategoryName(name),
                new EquipmentCategoryDescription(description),
                type,
                supportsSoftware,
                createdAt,
                updatedAt
        );
    }

    public void update(String name, String description, EquipmentCategoryType type, boolean supportsSoftware) {
        this.name = new EquipmentCategoryName(name);
        this.description = new EquipmentCategoryDescription(description);
        this.type = Objects.requireNonNull(type, "El tipo de la categoria de equipo es obligatorio");
        this.supportsSoftware = supportsSoftware;
        this.updatedAt = DomainTimestamp.now();
    }

    public EquipmentCategoryId id() { return id; }
    public EquipmentCategoryName name() { return name; }
    public EquipmentCategoryDescription description() { return description; }
    public EquipmentCategoryType type() { return type; }
    public boolean supportsSoftware() { return supportsSoftware; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
