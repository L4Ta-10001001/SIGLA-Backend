package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;

@Service
public class ListSessionsByDateUseCase {

    private final SessionRepository sessionRepository;

    public ListSessionsByDateUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional(readOnly = true)
    public List<SessionResponse> execute(LocalDate date) {
        return sessionRepository.findAllByDate(SessionDate.from(date)).stream()
                .map(SessionResponse::from)
                .toList();
    }
}
