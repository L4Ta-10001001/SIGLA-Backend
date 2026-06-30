package com.sigla.sigla_backend.academic.application.program.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramHasSubjectsException;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;

@Service
public class DeleteAcademicProgramUseCase {

    private final AcademicProgramRepository academicProgramRepository;

    public DeleteAcademicProgramUseCase(AcademicProgramRepository academicProgramRepository) {
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional
    public void execute(UUID id) {
        AcademicProgramId academicProgramId = AcademicProgramId.from(id);

        academicProgramRepository.findById(academicProgramId)
            .orElseThrow(() -> new AcademicProgramNotFoundException(id));

        if (academicProgramRepository.hasAssociatedSubjects(academicProgramId)) {
            throw new AcademicProgramHasSubjectsException(id);
        }

        academicProgramRepository.deleteById(academicProgramId);
    }
}
