package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;

@Service
public class ListPublicSessionsTodayUseCase {

    private final PublicStatusQueryRepository publicStatusQueryRepository;
    private final Clock clock;

    public ListPublicSessionsTodayUseCase(PublicStatusQueryRepository publicStatusQueryRepository) {
        this.publicStatusQueryRepository = publicStatusQueryRepository;
        this.clock = Clock.systemDefaultZone();
    }

    @Transactional(readOnly = true)
    public List<PublicSessionTodayResponse> execute() {
        return publicStatusQueryRepository.getSessionsToday(LocalDate.now(clock));
    }
}
