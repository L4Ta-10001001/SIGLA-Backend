package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentImageJpaRepository extends JpaRepository<IncidentImageJpaEntity, UUID> {

    List<IncidentImageJpaEntity> findByIncidentId(UUID incidentId);

    long countByIncidentId(UUID incidentId);

    Optional<IncidentImageJpaEntity> findByIdAndIncidentId(UUID id, UUID incidentId);
}
