package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetWorkstationUseCase {

    private final WorkstationRepository repository;

    public GetWorkstationUseCase(WorkstationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public WorkstationResponse execute(UUID id) {
        return repository.findById(WorkstationId.of(id))
                .map(WorkstationResponse::from)
                .orElseThrow(() -> new WorkstationNotFoundException(id.toString()));
    }
}
