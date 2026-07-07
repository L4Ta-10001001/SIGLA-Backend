package com.sigla.sigla_backend.incident.domain.repository;

import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentCode;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;

import java.util.List;
import java.util.Optional;

public interface IncidentRepository {
    Incident save(Incident incident);
    Optional<Incident> findById(IncidentId id);
    List<Incident> findAll();
    List<Incident> findByLaboratoryId(LaboratoryId laboratoryId);
    boolean existsByCode(IncidentCode code);
    boolean existsByCodeExcludingId(IncidentCode code, IncidentId id);
}
