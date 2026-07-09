package com.sigla.sigla_backend.academic.application.subject.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.SubjectHasSchedulesOrSessionsException;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

@Service
public class DeleteSubjectUseCase {

    private final SubjectRepository subjectRepository;

    public DeleteSubjectUseCase(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var subjectId = SubjectId.from(id);

        subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(id));

        if (subjectRepository.hasAssociatedSchedulesOrSessions(subjectId)) {
            throw new SubjectHasSchedulesOrSessionsException(id);
        }

        subjectRepository.deleteById(subjectId);
    }
}
