package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;
import com.sigla.sigla_backend.shared.application.dto.PagedResponse;

@Service
public class GetPublicLaboratoriesStatusUseCase {

    public static final int DEFAULT_PAGE_SIZE = 12;

    private final PublicStatusQueryRepository publicStatusQueryRepository;
    private final Clock clock;

    public GetPublicLaboratoriesStatusUseCase(PublicStatusQueryRepository publicStatusQueryRepository) {
        this.publicStatusQueryRepository = publicStatusQueryRepository;
        this.clock = Clock.systemDefaultZone();
    }

    @Transactional(readOnly = true)
    public PagedResponse<PublicLaboratoryStatusResponse> execute(
            LocalDate date, Integer page, Integer size, UUID facultyId, String search) {
        var today = LocalDate.now(clock);
        var resolvedDate = date == null ? today : date;
        var resolvedPage = page == null || page < 0 ? 0 : page;
        var resolvedSize = size == null || size <= 0 ? DEFAULT_PAGE_SIZE : size;
        // "currentSession"/"nextSession" only make sense as a live indicator for today;
        // for any other date there is no "now" to compare against, so they stay null.
        var now = resolvedDate.equals(today) ? LocalTime.now(clock) : null;
        return publicStatusQueryRepository.getLaboratoriesStatus(
                resolvedDate, now, resolvedPage, resolvedSize, facultyId, search);
    }
}
