package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LaboratoryImageJpaRepository extends JpaRepository<LaboratoryImageJpaEntity, UUID> {

    List<LaboratoryImageJpaEntity> findByLaboratoryId(UUID laboratoryId);

    List<LaboratoryImageJpaEntity> findByLaboratoryIdOrderByCoverDescCreatedAtAsc(UUID laboratoryId);

    long countByLaboratoryId(UUID laboratoryId);

    Optional<LaboratoryImageJpaEntity> findByIdAndLaboratoryId(UUID id, UUID laboratoryId);
}
