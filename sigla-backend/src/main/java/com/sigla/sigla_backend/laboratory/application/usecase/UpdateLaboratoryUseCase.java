package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.application.command.UpdateLaboratoryCommand;
import com.sigla.sigla_backend.laboratory.domain.exception.FacultyNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCodeAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.service.FacultyChecker;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

@Service
public class UpdateLaboratoryUseCase {

    private final LaboratoryRepository repository;
    private final LaboratoryCategoryRepository categoryRepository;
    private final FacultyChecker facultyChecker;

    public UpdateLaboratoryUseCase(LaboratoryRepository repository,
                                   LaboratoryCategoryRepository categoryRepository,
                                   FacultyChecker facultyChecker) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
        this.facultyChecker = facultyChecker;
    }

    @Transactional
    public LaboratoryResponse execute(UpdateLaboratoryCommand command) {
        var laboratory = repository.findById(LaboratoryId.of(command.id()))
                .orElseThrow(() -> new LaboratoryNotFoundException(command.id().toString()));

        boolean codeChanged = !laboratory.code().value().equals(command.code());
        if (codeChanged && repository.existsByCode(new LaboratoryCode(command.code()))) {
            throw new LaboratoryCodeAlreadyExistsException(command.code());
        }

        var facultyId = FacultyId.from(command.facultyId());
        if (!facultyChecker.existsFaculty(facultyId)) {
            throw new FacultyNotValidException(command.facultyId());
        }

        var categoryId = LaboratoryCategoryId.of(command.categoryId());
        if (categoryRepository.findById(categoryId).isEmpty()) {
            throw new LaboratoryCategoryNotValidException(command.categoryId());
        }

        laboratory.update(facultyId, categoryId, command.code(), command.name(), command.capacity());
        return LaboratoryResponse.from(repository.save(laboratory));
    }
}
