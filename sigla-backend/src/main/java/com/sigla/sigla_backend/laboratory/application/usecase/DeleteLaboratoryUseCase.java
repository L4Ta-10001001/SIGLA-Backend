package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasEquipmentException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasSchedulesException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasWorkstationsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteLaboratoryUseCase {

    private final LaboratoryRepository repository;

    public DeleteLaboratoryUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var laboratoryId = LaboratoryId.of(id);

        if (repository.findById(laboratoryId).isEmpty()) {
            throw new LaboratoryNotFoundException(id.toString());
        }
        if (repository.hasSchedulesOrSessions(laboratoryId)) {
            throw new LaboratoryHasSchedulesException(id.toString());
        }
        if (repository.hasWorkstations(laboratoryId)) {
            throw new LaboratoryHasWorkstationsException(id.toString());
        }
        if (repository.hasEquipment(laboratoryId)) {
            throw new LaboratoryHasEquipmentException(id.toString());
        }

        repository.deleteById(laboratoryId);
    }
}
