package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkstationJpaRepository extends JpaRepository<WorkstationJpaEntity, UUID> {

    List<WorkstationJpaEntity> findByLaboratoryId(UUID laboratoryId);
    boolean existsByCode(String code);
    boolean existsByCodeAndIdNot(String code, UUID id);
    boolean existsByLaboratoryIdAndRowNumberAndColumnNumber(UUID laboratoryId, int rowNumber, int columnNumber);
    boolean existsByLaboratoryIdAndRowNumberAndColumnNumberAndIdNot(UUID laboratoryId, int rowNumber,
                                                                    int columnNumber, UUID id);
}
