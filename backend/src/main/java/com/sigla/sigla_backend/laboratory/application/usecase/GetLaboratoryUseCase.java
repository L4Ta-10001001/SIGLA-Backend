package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

import java.util.UUID;

@Service
public class GetLaboratoryUseCase {

    private final LaboratoryRepository repository;

    public GetLaboratoryUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public LaboratoryResponse execute(UUID id) {
        return repository.findById(LaboratoryId.of(id))
                .map(LaboratoryResponse::from)
                .orElseThrow(() -> new LaboratoryNotFoundException(id.toString()));
    }
}