package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.command.UpdateWorkstationStatusCommand;
import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateWorkstationStatusUseCase {

    private final WorkstationRepository repository;

    public UpdateWorkstationStatusUseCase(WorkstationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public WorkstationResponse execute(UpdateWorkstationStatusCommand command) {
        var workstation = repository.findById(WorkstationId.of(command.id()))
                .orElseThrow(() -> new WorkstationNotFoundException(command.id().toString()));

        workstation.changeStatus(command.status());
        return WorkstationResponse.from(repository.save(workstation));
    }
}
