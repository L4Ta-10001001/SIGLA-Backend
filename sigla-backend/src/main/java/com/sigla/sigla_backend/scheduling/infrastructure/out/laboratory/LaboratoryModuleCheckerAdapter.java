package com.sigla.sigla_backend.scheduling.infrastructure.out.laboratory;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.scheduling.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;

@Component
public class LaboratoryModuleCheckerAdapter implements LaboratoryChecker {

    private final LaboratoryRepository laboratoryRepository;

    public LaboratoryModuleCheckerAdapter(LaboratoryRepository laboratoryRepository) {
        this.laboratoryRepository = laboratoryRepository;
    }

    @Override
    public boolean existsActiveLaboratory(LaboratoryId laboratoryId) {
        var laboratoryDomainId = com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId.of(
                laboratoryId.value());

        return laboratoryRepository.findById(laboratoryDomainId)
                .map(laboratory -> laboratory.isActive())
                .orElse(false);
    }
}
