package com.sigla.sigla_backend.laboratory.application.category.usecase;

import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetLaboratoryCategoryUseCase {

    private final LaboratoryCategoryRepository repository;

    public GetLaboratoryCategoryUseCase(LaboratoryCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public LaboratoryCategoryResponse execute(UUID id) {
        return repository.findById(LaboratoryCategoryId.of(id))
                .map(LaboratoryCategoryResponse::from)
                .orElseThrow(() -> new LaboratoryCategoryNotFoundException(id.toString()));
    }
}
