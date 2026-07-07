package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteWorkstationUseCase {

    private final WorkstationRepository repository;

    public DeleteWorkstationUseCase(WorkstationRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var workstationId = WorkstationId.of(id);
        if (repository.findById(workstationId).isEmpty()) {
            throw new WorkstationNotFoundException(id.toString());
        }

        repository.deleteById(workstationId);
    }
}
