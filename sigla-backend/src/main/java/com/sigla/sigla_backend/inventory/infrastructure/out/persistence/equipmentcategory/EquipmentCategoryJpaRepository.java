package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EquipmentCategoryJpaRepository extends JpaRepository<EquipmentCategoryJpaEntity, UUID> {
    boolean existsByName(String name);
    boolean existsByNameAndIdNot(String name, UUID id);
}
