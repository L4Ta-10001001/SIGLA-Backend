package com.sigla.sigla_backend.academic.application.faculty.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.faculty.command.CreateFacultyCommand;
import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.domain.exception.FacultyAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.model.Faculty;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyName;

@Service
public class CreateFacultyUseCase {

    private final FacultyRepository facultyRepository;

    public CreateFacultyUseCase(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Transactional
    public FacultyResponse execute(CreateFacultyCommand command) {
        var facultyName = FacultyName.of(command.name());

        if (facultyRepository.existsByName(facultyName.value())) {
            throw new FacultyAlreadyExistsException(facultyName.value());
        }

        var faculty = Faculty.create(facultyName.value());
        return FacultyResponse.from(facultyRepository.save(faculty));
    }
}
