package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;

@Service
public class GetSessionUseCase {

    private final SessionRepository sessionRepository;

    public GetSessionUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional(readOnly = true)
    public SessionResponse execute(UUID id) {
        return sessionRepository.findById(SessionId.from(id))
                .map(SessionResponse::from)
                .orElseThrow(() -> new SessionNotFoundException(id));
    }
}
