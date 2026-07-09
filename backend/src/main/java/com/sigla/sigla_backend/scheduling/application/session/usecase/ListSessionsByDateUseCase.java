package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;

@Service
public class ListSessionsByDateUseCase {

    private final SessionRepository sessionRepository;

    public ListSessionsByDateUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional(readOnly = true)
    public List<SessionResponse> execute(LocalDate date, UUID academicPeriodId, SessionStatus status) {
        return sessionRepository.findAllByDate(SessionDate.from(date)).stream()
                .filter(session -> academicPeriodId == null || session.academicPeriodId().value().equals(academicPeriodId))
                .filter(session -> status == null || session.status() == status)
                .map(SessionResponse::from)
                .toList();
    }
}
