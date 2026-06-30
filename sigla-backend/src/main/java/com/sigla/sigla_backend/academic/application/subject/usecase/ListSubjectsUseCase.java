package com.sigla.sigla_backend.academic.application.subject.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;

@Service
public class ListSubjectsUseCase {

    private final SubjectRepository subjectRepository;

    public ListSubjectsUseCase(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Transactional(readOnly = true)
    public List<SubjectResponse> execute() {
        return subjectRepository.findAll()
            .stream()
            .map(SubjectResponse::from)
            .toList();
    }
}
