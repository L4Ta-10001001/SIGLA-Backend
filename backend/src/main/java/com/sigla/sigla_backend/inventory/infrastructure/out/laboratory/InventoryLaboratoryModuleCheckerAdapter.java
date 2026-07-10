package com.sigla.sigla_backend.inventory.infrastructure.out.laboratory;

import com.sigla.sigla_backend.inventory.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import org.springframework.stereotype.Component;

@Component
public class InventoryLaboratoryModuleCheckerAdapter implements LaboratoryChecker {

    private final LaboratoryRepository laboratoryRepository;

    public InventoryLaboratoryModuleCheckerAdapter(LaboratoryRepository laboratoryRepository) {
        this.laboratoryRepository = laboratoryRepository;
    }

    @Override
    public boolean existsLaboratory(LaboratoryId laboratoryId) {
        var laboratoryDomainId = com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId.of(
                laboratoryId.value());

        return laboratoryRepository.findById(laboratoryDomainId).isPresent();
    }

    @Override
    public int getCapacity(LaboratoryId laboratoryId) {
        var laboratoryDomainId = com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId.of(
                laboratoryId.value());

        return laboratoryRepository.findById(laboratoryDomainId)
                .map(com.sigla.sigla_backend.laboratory.domain.model.Laboratory::capacity)
                .orElse(0);
    }
}
