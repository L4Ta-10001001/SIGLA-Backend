package com.sigla.sigla_backend.laboratory.application.usecase;

import com.sigla.sigla_backend.laboratory.application.command.CreateLaboratoryCommand;
import com.sigla.sigla_backend.laboratory.domain.exception.FacultyNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCodeAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.service.FacultyChecker;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;

@Service
public class CreateLaboratoryUseCase {

    private final LaboratoryRepository repository;
    private final LaboratoryCategoryRepository categoryRepository;
    private final FacultyChecker facultyChecker;

    public CreateLaboratoryUseCase(LaboratoryRepository repository,
                                   LaboratoryCategoryRepository categoryRepository,
                                   FacultyChecker facultyChecker) {
        this.repository = repository;
        this.categoryRepository = categoryRepository;
        this.facultyChecker = facultyChecker;
    }

    @Transactional
    public LaboratoryResponse execute(CreateLaboratoryCommand command) {
        if (repository.existsByCode(new LaboratoryCode(command.code()))) {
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

        var laboratory = Laboratory.create(
                facultyId,
                categoryId,
                command.code(),
                command.name(),
                command.capacity()
        );

        return LaboratoryResponse.from(repository.save(laboratory));
    }
}
