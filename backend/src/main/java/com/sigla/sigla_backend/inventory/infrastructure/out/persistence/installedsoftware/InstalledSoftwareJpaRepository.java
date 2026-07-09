package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.installedsoftware;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InstalledSoftwareJpaRepository extends JpaRepository<InstalledSoftwareJpaEntity, UUID> {
    List<InstalledSoftwareJpaEntity> findByEquipmentId(UUID equipmentId);
}
