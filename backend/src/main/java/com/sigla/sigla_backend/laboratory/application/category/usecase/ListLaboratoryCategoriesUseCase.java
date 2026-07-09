package com.sigla.sigla_backend.laboratory.application.category.usecase;

import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListLaboratoryCategoriesUseCase {

    private final LaboratoryCategoryRepository repository;

    public ListLaboratoryCategoriesUseCase(LaboratoryCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<LaboratoryCategoryResponse> execute() {
        return repository.findAll().stream()
                .map(LaboratoryCategoryResponse::from)
                .toList();
    }
}
