package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.building;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BuildingJpaRepository extends JpaRepository<BuildingJpaEntity, UUID> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, UUID id);
}
