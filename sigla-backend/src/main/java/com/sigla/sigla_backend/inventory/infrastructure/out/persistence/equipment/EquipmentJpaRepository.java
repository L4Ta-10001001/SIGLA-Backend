package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EquipmentJpaRepository extends JpaRepository<EquipmentJpaEntity, UUID> {

    List<EquipmentJpaEntity> findByLaboratoryId(UUID laboratoryId);
    List<EquipmentJpaEntity> findByWorkstationId(UUID workstationId);
    boolean existsByCode(String code);
    boolean existsByCodeAndIdNot(String code, UUID id);
    boolean existsByWorkstationId(UUID workstationId);
    boolean existsByWorkstationIdAndIdNot(UUID workstationId, UUID id);
}
