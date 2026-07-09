package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;

@Service
public class GetPublicLaboratoriesStatusUseCase {

    private final PublicStatusQueryRepository publicStatusQueryRepository;
    private final Clock clock;

    public GetPublicLaboratoriesStatusUseCase(PublicStatusQueryRepository publicStatusQueryRepository) {
        this.publicStatusQueryRepository = publicStatusQueryRepository;
        this.clock = Clock.systemDefaultZone();
    }

    @Transactional(readOnly = true)
    public List<PublicLaboratoryStatusResponse> execute() {
        return publicStatusQueryRepository.getLaboratoriesStatus(LocalDate.now(clock), LocalTime.now(clock));
    }
}
