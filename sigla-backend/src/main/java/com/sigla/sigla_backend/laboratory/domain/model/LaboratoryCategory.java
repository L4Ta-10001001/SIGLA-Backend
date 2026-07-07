package com.sigla.sigla_backend.laboratory.domain.model;

import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryDescription;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class LaboratoryCategory {

    private final LaboratoryCategoryId id;
    private LaboratoryCategoryName name;
    private LaboratoryCategoryDescription description;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private LaboratoryCategory(LaboratoryCategoryId id, LaboratoryCategoryName name,
                               LaboratoryCategoryDescription description,
                               DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la categoria de laboratorio es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre de la categoria de laboratorio es obligatorio");
        this.description = Objects.requireNonNull(description, "La descripcion de la categoria de laboratorio es obligatoria");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la categoria de laboratorio es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la categoria de laboratorio es obligatoria");
    }

    public static LaboratoryCategory create(String name, String description) {
        var now = DomainTimestamp.now();
        return new LaboratoryCategory(
                LaboratoryCategoryId.generate(),
                new LaboratoryCategoryName(name),
                new LaboratoryCategoryDescription(description),
                now,
                now
        );
    }

    public static LaboratoryCategory restore(LaboratoryCategoryId id, String name, String description,
                                             DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new LaboratoryCategory(
                id,
                new LaboratoryCategoryName(name),
                new LaboratoryCategoryDescription(description),
                createdAt,
                updatedAt
        );
    }

    public void update(String name, String description) {
        this.name = new LaboratoryCategoryName(name);
        this.description = new LaboratoryCategoryDescription(description);
        this.updatedAt = DomainTimestamp.now();
    }

    public LaboratoryCategoryId id() { return id; }
    public LaboratoryCategoryName name() { return name; }
    public LaboratoryCategoryDescription description() { return description; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
