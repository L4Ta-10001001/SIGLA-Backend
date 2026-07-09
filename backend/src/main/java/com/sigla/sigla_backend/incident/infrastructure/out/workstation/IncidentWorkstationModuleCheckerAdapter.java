package com.sigla.sigla_backend.incident.infrastructure.out.workstation;

import com.sigla.sigla_backend.incident.domain.service.WorkstationChecker;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.incident.domain.valueobject.WorkstationId;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import org.springframework.stereotype.Component;

@Component
public class IncidentWorkstationModuleCheckerAdapter implements WorkstationChecker {

    private final WorkstationRepository workstationRepository;

    public IncidentWorkstationModuleCheckerAdapter(WorkstationRepository workstationRepository) {
        this.workstationRepository = workstationRepository;
    }

    @Override
    public boolean existsWorkstation(WorkstationId workstationId) {
        var workstationDomainId = com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId.of(
                workstationId.value());

        return workstationRepository.findById(workstationDomainId).isPresent();
    }

    @Override
    public boolean belongsToLaboratory(WorkstationId workstationId, LaboratoryId laboratoryId) {
        var workstationDomainId = com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId.of(
                workstationId.value());

        return workstationRepository.findById(workstationDomainId)
                .map(workstation -> workstation.laboratoryId().value().equals(laboratoryId.value()))
                .orElse(false);
    }
}
