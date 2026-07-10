package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;
import java.util.Optional;

public class Building {

    private final BuildingId id;
    private BuildingName name;
    private String description;
    private Integer totalFloors;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Building(BuildingId id, BuildingName name, String description, Integer totalFloors,
                     DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        validateDescription(description);
        validateTotalFloors(totalFloors);
        this.id = Objects.requireNonNull(id, "El identificador del edificio es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre del edificio es obligatorio");
        this.description = description;
        this.totalFloors = totalFloors;
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del edificio es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del edificio es obligatoria");
    }

    public static Building create(String name, String description, Integer totalFloors) {
        var now = DomainTimestamp.now();
        return new Building(BuildingId.generate(), new BuildingName(name), description, totalFloors, now, now);
    }

    public static Building restore(BuildingId id, String name, String description, Integer totalFloors,
                                   DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Building(id, new BuildingName(name), description, totalFloors, createdAt, updatedAt);
    }

    public void update(String name, String description, Integer totalFloors) {
        validateDescription(description);
        validateTotalFloors(totalFloors);
        this.name = new BuildingName(name);
        this.description = description;
        this.totalFloors = totalFloors;
        this.updatedAt = DomainTimestamp.now();
    }

    private void validateDescription(String description) {
        if (description != null && description.length() > 255) {
            throw new IllegalArgumentException("La descripcion del edificio no debe superar 255 caracteres");
        }
    }

    private void validateTotalFloors(Integer totalFloors) {
        if (totalFloors != null && totalFloors <= 0) {
            throw new IllegalArgumentException("La cantidad de pisos del edificio debe ser mayor que cero");
        }
    }

    public BuildingId id() { return id; }
    public BuildingName name() { return name; }
    public Optional<String> description() { return Optional.ofNullable(description); }
    public Optional<Integer> totalFloors() { return Optional.ofNullable(totalFloors); }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
