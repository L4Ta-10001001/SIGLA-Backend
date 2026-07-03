package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;

@Service
public class CancelSessionUseCase {

    private final SessionRepository sessionRepository;

    public CancelSessionUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional
    public SessionResponse execute(UUID id) {
        var session = sessionRepository.findById(SessionId.from(id))
                .orElseThrow(() -> new SessionNotFoundException(id));

        session.cancel();
        return SessionResponse.from(sessionRepository.save(session));
    }
}
