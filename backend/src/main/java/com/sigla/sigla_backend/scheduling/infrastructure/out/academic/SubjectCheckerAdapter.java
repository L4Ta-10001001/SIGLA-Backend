package com.sigla.sigla_backend.scheduling.infrastructure.out.academic;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.scheduling.domain.service.SubjectChecker;

@Component
public class SubjectCheckerAdapter implements SubjectChecker {

    private final SubjectRepository subjectRepository;

    public SubjectCheckerAdapter(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public boolean existsSubject(SubjectId subjectId) {
        return subjectRepository.findById(subjectId).isPresent();
    }
}
