package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;

@Service
public class ListSessionsUseCase {

    private final SessionRepository sessionRepository;

    public ListSessionsUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional(readOnly = true)
    public List<SessionResponse> execute() {
        return sessionRepository.findAll().stream()
                .map(SessionResponse::from)
                .toList();
    }
}
