package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;

@Service
public class ListSessionsByLaboratoryUseCase {

    private final SessionRepository sessionRepository;

    public ListSessionsByLaboratoryUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional(readOnly = true)
    public List<SessionResponse> execute(UUID laboratoryId) {
        return sessionRepository.findAllByLaboratoryId(LaboratoryId.from(laboratoryId)).stream()
                .map(SessionResponse::from)
                .toList();
    }
}
