package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation;

import com.sigla.sigla_backend.inventory.domain.service.WorkstationChecker;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Component;

@Component
public class WorkstationCheckerAdapter implements WorkstationChecker {

    private final WorkstationJpaRepository jpaRepository;

    public WorkstationCheckerAdapter(WorkstationJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsWorkstation(WorkstationId workstationId) {
        return jpaRepository.existsById(workstationId.value());
    }

    @Override
    public boolean belongsToLaboratory(WorkstationId workstationId, LaboratoryId laboratoryId) {
        return jpaRepository.findById(workstationId.value())
                .map(workstation -> workstation.getLaboratoryId().equals(laboratoryId.value()))
                .orElse(false);
    }
}
