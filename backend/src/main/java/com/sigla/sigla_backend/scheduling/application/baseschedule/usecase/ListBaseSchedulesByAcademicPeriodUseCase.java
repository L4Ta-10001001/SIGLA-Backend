package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.AcademicPeriodNotValidException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.service.AcademicPeriodChecker;

@Service
public class ListBaseSchedulesByAcademicPeriodUseCase {

    private final BaseScheduleRepository baseScheduleRepository;
    private final AcademicPeriodChecker academicPeriodChecker;

    public ListBaseSchedulesByAcademicPeriodUseCase(
            BaseScheduleRepository baseScheduleRepository,
            AcademicPeriodChecker academicPeriodChecker) {
        this.baseScheduleRepository = baseScheduleRepository;
        this.academicPeriodChecker = academicPeriodChecker;
    }

    @Transactional(readOnly = true)
    public List<BaseScheduleResponse> execute(UUID academicPeriodUuid) {
        var academicPeriodId = AcademicPeriodId.from(academicPeriodUuid);
        if (!academicPeriodChecker.existsAcademicPeriod(academicPeriodId)) {
            throw new AcademicPeriodNotValidException(academicPeriodUuid);
        }

        return baseScheduleRepository.findAllByAcademicPeriodId(academicPeriodId)
            .stream()
            .map(BaseScheduleResponse::from)
            .toList();
    }
}
