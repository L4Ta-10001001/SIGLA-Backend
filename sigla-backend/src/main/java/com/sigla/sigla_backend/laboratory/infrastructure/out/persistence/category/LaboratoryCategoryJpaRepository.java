package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.category;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LaboratoryCategoryJpaRepository extends JpaRepository<LaboratoryCategoryJpaEntity, UUID> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, UUID id);
}
