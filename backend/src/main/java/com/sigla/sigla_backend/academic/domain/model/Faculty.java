package com.sigla.sigla_backend.academic.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.FacultyName;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class Faculty {

    private final FacultyId id;
    private FacultyName name;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Faculty(FacultyId id, FacultyName name, DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la facultad es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre de la facultad es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la facultad es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la facultad es obligatoria");
    }

    public static Faculty create(String name) {
        var now = DomainTimestamp.now();
        return new Faculty(FacultyId.newId(), FacultyName.of(name), now, now);
    }

    public static Faculty restore(FacultyId id, String name, DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new Faculty(id, FacultyName.of(name), createdAt, updatedAt);
    }

    public void rename(String newName) {
        this.name = FacultyName.of(newName);
        this.updatedAt = DomainTimestamp.now();
    }

    public FacultyId id() {
        return id;
    }

    public FacultyName name() {
        return name;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
