package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidenttype;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IncidentTypeJpaRepository extends JpaRepository<IncidentTypeJpaEntity, UUID> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, UUID id);
}
