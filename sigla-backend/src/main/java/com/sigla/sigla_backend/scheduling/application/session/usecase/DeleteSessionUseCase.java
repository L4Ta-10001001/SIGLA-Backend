package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.domain.exception.SessionNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;

@Service
public class DeleteSessionUseCase {

    private final SessionRepository sessionRepository;

    public DeleteSessionUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var sessionId = SessionId.from(id);
        sessionRepository.findById(sessionId)
                .orElseThrow(() -> new SessionNotFoundException(id));

        sessionRepository.deleteById(sessionId);
    }
}
