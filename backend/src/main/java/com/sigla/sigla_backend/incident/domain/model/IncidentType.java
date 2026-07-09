package com.sigla.sigla_backend.incident.domain.model;

import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeDescription;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class IncidentType {

    private final IncidentTypeId id;
    private IncidentTypeName name;
    private IncidentTypeDescription description;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private IncidentType(IncidentTypeId id, IncidentTypeName name, IncidentTypeDescription description,
                         DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del tipo de incidencia es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre del tipo de incidencia es obligatorio");
        this.description = Objects.requireNonNull(description, "La descripcion del tipo de incidencia es obligatoria");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del tipo de incidencia es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del tipo de incidencia es obligatoria");
    }

    public static IncidentType create(String name, String description) {
        var now = DomainTimestamp.now();
        return new IncidentType(
                IncidentTypeId.generate(),
                new IncidentTypeName(name),
                new IncidentTypeDescription(description),
                now,
                now
        );
    }

    public static IncidentType restore(IncidentTypeId id, String name, String description,
                                       DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new IncidentType(
                id,
                new IncidentTypeName(name),
                new IncidentTypeDescription(description),
                createdAt,
                updatedAt
        );
    }

    public void update(String name, String description) {
        this.name = new IncidentTypeName(name);
        this.description = new IncidentTypeDescription(description);
        this.updatedAt = DomainTimestamp.now();
    }

    public IncidentTypeId id() { return id; }
    public IncidentTypeName name() { return name; }
    public IncidentTypeDescription description() { return description; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
