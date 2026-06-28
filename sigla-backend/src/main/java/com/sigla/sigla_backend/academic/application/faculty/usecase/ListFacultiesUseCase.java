package com.sigla.sigla_backend.academic.application.faculty.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;

@Service
public class ListFacultiesUseCase {

    private final FacultyRepository facultyRepository;

    public ListFacultiesUseCase(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Transactional(readOnly = true)
    public List<FacultyResponse> execute() {
        return facultyRepository.findAll()
            .stream()
            .map(FacultyResponse::from)
            .toList();
    }
}
