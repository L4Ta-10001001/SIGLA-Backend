package com.sigla.sigla_backend.academic.application.subject.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;

@Service
public class ListSubjectsByAcademicProgramUseCase {

    private final SubjectRepository subjectRepository;
    private final AcademicProgramRepository academicProgramRepository;

    public ListSubjectsByAcademicProgramUseCase(
            SubjectRepository subjectRepository,
            AcademicProgramRepository academicProgramRepository) {
        this.subjectRepository = subjectRepository;
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional(readOnly = true)
    public List<SubjectResponse> execute(UUID academicProgramId) {
        var programId = AcademicProgramId.from(academicProgramId);

        academicProgramRepository.findById(programId)
            .orElseThrow(() -> new AcademicProgramNotFoundException(academicProgramId));

        return subjectRepository.findAllByAcademicProgramId(programId)
            .stream()
            .map(SubjectResponse::from)
            .toList();
    }
}
