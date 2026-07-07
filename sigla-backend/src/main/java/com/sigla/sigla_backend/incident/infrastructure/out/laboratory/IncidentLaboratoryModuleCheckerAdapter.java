package com.sigla.sigla_backend.incident.infrastructure.out.laboratory;

import com.sigla.sigla_backend.incident.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import org.springframework.stereotype.Component;

@Component
public class IncidentLaboratoryModuleCheckerAdapter implements LaboratoryChecker {

    private final LaboratoryRepository laboratoryRepository;

    public IncidentLaboratoryModuleCheckerAdapter(LaboratoryRepository laboratoryRepository) {
        this.laboratoryRepository = laboratoryRepository;
    }

    @Override
    public boolean existsLaboratory(LaboratoryId laboratoryId) {
        var laboratoryDomainId = com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId.of(
                laboratoryId.value());

        return laboratoryRepository.findById(laboratoryDomainId).isPresent();
    }
}
