package com.sigla.sigla_backend.laboratory.application.category.usecase;

import com.sigla.sigla_backend.laboratory.application.category.command.UpdateLaboratoryCategoryCommand;
import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateLaboratoryCategoryUseCase {

    private final LaboratoryCategoryRepository repository;

    public UpdateLaboratoryCategoryUseCase(LaboratoryCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LaboratoryCategoryResponse execute(UpdateLaboratoryCategoryCommand command) {
        var categoryId = LaboratoryCategoryId.of(command.id());
        var category = repository.findById(categoryId)
                .orElseThrow(() -> new LaboratoryCategoryNotFoundException(command.id().toString()));

        if (repository.existsByNameExcludingId(new LaboratoryCategoryName(command.name()), categoryId)) {
            throw new LaboratoryCategoryAlreadyExistsException(command.name());
        }

        category.update(command.name(), command.description());
        return LaboratoryCategoryResponse.from(repository.save(category));
    }
}
