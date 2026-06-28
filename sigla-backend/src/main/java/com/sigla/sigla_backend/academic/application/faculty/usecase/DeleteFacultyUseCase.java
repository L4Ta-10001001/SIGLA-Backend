package com.sigla.sigla_backend.academic.application.faculty.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.FacultyHasProgramsException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Service
public class DeleteFacultyUseCase {

    private final FacultyRepository facultyRepository;

    public DeleteFacultyUseCase(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var facultyId = FacultyId.from(id);

        facultyRepository.findById(facultyId)
            .orElseThrow(() -> new FacultyNotFoundException(id));

        if (facultyRepository.hasAssociatedPrograms(facultyId)) {
            throw new FacultyHasProgramsException(id);
        }

        facultyRepository.deleteById(facultyId);
    }
}
