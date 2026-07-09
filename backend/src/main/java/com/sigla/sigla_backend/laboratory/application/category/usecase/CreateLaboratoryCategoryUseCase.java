package com.sigla.sigla_backend.laboratory.application.category.usecase;

import com.sigla.sigla_backend.laboratory.application.category.command.CreateLaboratoryCategoryCommand;
import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryCategory;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateLaboratoryCategoryUseCase {

    private final LaboratoryCategoryRepository repository;

    public CreateLaboratoryCategoryUseCase(LaboratoryCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LaboratoryCategoryResponse execute(CreateLaboratoryCategoryCommand command) {
        if (repository.existsByName(new LaboratoryCategoryName(command.name()))) {
            throw new LaboratoryCategoryAlreadyExistsException(command.name());
        }

        return LaboratoryCategoryResponse.from(repository.save(
                LaboratoryCategory.create(command.name(), command.description())));
    }
}
