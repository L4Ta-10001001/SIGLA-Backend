package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.application.command.CreateLaboratoryCommand;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCodeAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

@Service
public class CreateLaboratoryUseCase {

    private final LaboratoryRepository repository;

    public CreateLaboratoryUseCase(LaboratoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LaboratoryResponse execute(CreateLaboratoryCommand command) {
        if (repository.existsByCode(new LaboratoryCode(command.code()))) {
            throw new LaboratoryCodeAlreadyExistsException(command.code());
        }

        var laboratory = Laboratory.create(
                command.code(),
                command.name(),
                command.type(),
                command.capacity()
        );

        return LaboratoryResponse.from(repository.save(laboratory));
    }
}