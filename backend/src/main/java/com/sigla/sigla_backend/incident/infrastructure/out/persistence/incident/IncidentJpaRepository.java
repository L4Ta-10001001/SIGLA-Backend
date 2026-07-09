package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incident;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface IncidentJpaRepository extends JpaRepository<IncidentJpaEntity, UUID> {
    List<IncidentJpaEntity> findByLaboratoryId(UUID laboratoryId);
    boolean existsByCode(String code);
    boolean existsByCodeAndIdNot(String code, UUID id);
}
