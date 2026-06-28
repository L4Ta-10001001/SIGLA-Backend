package com.sigla.sigla_backend.academic.application.faculty.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.faculty.command.UpdateFacultyCommand;
import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.domain.exception.FacultyAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyName;

@Service
public class UpdateFacultyUseCase {

    private final FacultyRepository facultyRepository;

    public UpdateFacultyUseCase(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Transactional
    public FacultyResponse execute(UpdateFacultyCommand command) {
        var facultyId = FacultyId.from(command.id());
        var facultyName = FacultyName.of(command.name());

        if (facultyRepository.existsByNameExcludingId(facultyName.value(), facultyId)) {
            throw new FacultyAlreadyExistsException(facultyName.value());
        }

        var faculty = facultyRepository.findById(facultyId)
            .orElseThrow(() -> new FacultyNotFoundException(command.id()));

        faculty.rename(facultyName.value());

        return FacultyResponse.from(facultyRepository.save(faculty));
    }
}
