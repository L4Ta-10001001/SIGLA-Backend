package com.sigla.sigla_backend.academic.application.program.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;

@Service
public class GetAcademicProgramUseCase {

    private final AcademicProgramRepository academicProgramRepository;

    public GetAcademicProgramUseCase(AcademicProgramRepository academicProgramRepository) {
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional(readOnly = true)
    public AcademicProgramResponse execute(UUID id) {
        return academicProgramRepository.findById(AcademicProgramId.from(id))
            .map(AcademicProgramResponse::from)
            .orElseThrow(() -> new AcademicProgramNotFoundException(id));
    }
}
