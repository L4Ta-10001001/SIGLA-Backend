package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListWorkstationsUseCase {

    private final WorkstationRepository repository;

    public ListWorkstationsUseCase(WorkstationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<WorkstationResponse> execute() {
        return repository.findAll().stream()
                .map(WorkstationResponse::from)
                .toList();
    }
}
