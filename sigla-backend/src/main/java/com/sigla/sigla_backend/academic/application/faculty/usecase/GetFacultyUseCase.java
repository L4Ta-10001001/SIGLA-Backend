package com.sigla.sigla_backend.academic.application.faculty.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Service
public class GetFacultyUseCase {

    private final FacultyRepository facultyRepository;

    public GetFacultyUseCase(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Transactional(readOnly = true)
    public FacultyResponse execute(UUID id) {
        return facultyRepository.findById(FacultyId.from(id))
            .map(FacultyResponse::from)
            .orElseThrow(() -> new FacultyNotFoundException(id));
    }
}
