package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.application.command.UpdateLaboratoryStatusCommand;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

@Service
public class UpdateLaboratoryStatusUseCase {

    private final LaboratoryRepository repository;

    public UpdateLaboratoryStatusUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LaboratoryResponse execute(UpdateLaboratoryStatusCommand command) {
        var laboratory = repository.findById(LaboratoryId.of(command.id()))
                .orElseThrow(() -> new LaboratoryNotFoundException(command.id().toString()));

        switch (command.status()) {
            case ACTIVE            -> laboratory.activate();
            case UNDER_MAINTENANCE -> laboratory.setMaintenance();
            case CLOSED            -> laboratory.close();
        }

        return LaboratoryResponse.from(repository.save(laboratory));
    }
}
