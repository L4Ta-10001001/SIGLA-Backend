package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListWorkstationsByLaboratoryUseCase {

    private final WorkstationRepository repository;

    public ListWorkstationsByLaboratoryUseCase(WorkstationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<WorkstationResponse> execute(UUID laboratoryId) {
        return repository.findByLaboratoryId(LaboratoryId.of(laboratoryId)).stream()
                .map(WorkstationResponse::from)
                .toList();
    }
}
