package com.sigla.sigla_backend.laboratory.application.category.usecase;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryHasLaboratoriesException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteLaboratoryCategoryUseCase {

    private final LaboratoryCategoryRepository repository;

    public DeleteLaboratoryCategoryUseCase(LaboratoryCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var categoryId = LaboratoryCategoryId.of(id);
        if (repository.findById(categoryId).isEmpty()) {
            throw new LaboratoryCategoryNotFoundException(id.toString());
        }
        if (repository.hasLaboratories(categoryId)) {
            throw new LaboratoryCategoryHasLaboratoriesException(id.toString());
        }

        repository.deleteById(categoryId);
    }
}
