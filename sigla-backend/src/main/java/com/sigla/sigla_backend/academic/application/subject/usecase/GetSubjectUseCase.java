package com.sigla.sigla_backend.academic.application.subject.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

@Service
public class GetSubjectUseCase {

    private final SubjectRepository subjectRepository;

    public GetSubjectUseCase(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Transactional(readOnly = true)
    public SubjectResponse execute(UUID id) {
        return subjectRepository.findById(SubjectId.from(id))
            .map(SubjectResponse::from)
            .orElseThrow(() -> new SubjectNotFoundException(id));
    }
}
