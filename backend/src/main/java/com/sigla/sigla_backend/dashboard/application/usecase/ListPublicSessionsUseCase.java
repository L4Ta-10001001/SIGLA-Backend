package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;

@Service
public class ListPublicSessionsUseCase {

    private final PublicStatusQueryRepository publicStatusQueryRepository;

    public ListPublicSessionsUseCase(PublicStatusQueryRepository publicStatusQueryRepository) {
        this.publicStatusQueryRepository = publicStatusQueryRepository;
    }

    @Transactional(readOnly = true)
    public List<PublicSessionTodayResponse> execute(
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            UUID laboratoryId,
            UUID facultyId,
            UUID academicProgramId,
            String search) {
        return publicStatusQueryRepository.getSessions(
                date, startTime, endTime, laboratoryId, facultyId, academicProgramId, search);
    }
}
