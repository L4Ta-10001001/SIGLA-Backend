package com.sigla.sigla_backend.academic.application.program.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;

@Service
public class ListAcademicProgramsUseCase {

    private final AcademicProgramRepository academicProgramRepository;

    public ListAcademicProgramsUseCase(AcademicProgramRepository academicProgramRepository) {
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional(readOnly = true)
    public List<AcademicProgramResponse> execute() {
        return academicProgramRepository.findAll()
            .stream()
            .map(AcademicProgramResponse::from)
            .toList();
    }
}
