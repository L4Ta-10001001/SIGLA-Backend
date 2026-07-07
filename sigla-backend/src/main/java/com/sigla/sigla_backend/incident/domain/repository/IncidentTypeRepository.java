package com.sigla.sigla_backend.incident.domain.repository;

import com.sigla.sigla_backend.incident.domain.model.IncidentType;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeName;

import java.util.List;
import java.util.Optional;

public interface IncidentTypeRepository {
    IncidentType save(IncidentType incidentType);
    Optional<IncidentType> findById(IncidentTypeId id);
    List<IncidentType> findAll();
    void deleteById(IncidentTypeId id);
    boolean existsByName(IncidentTypeName name);
    boolean existsByNameExcludingId(IncidentTypeName name, IncidentTypeId id);
    boolean hasIncidents(IncidentTypeId id);
}
