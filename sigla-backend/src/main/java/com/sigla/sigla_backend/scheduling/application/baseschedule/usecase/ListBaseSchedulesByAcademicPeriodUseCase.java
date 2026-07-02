package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;

@Service
public class ListBaseSchedulesByAcademicPeriodUseCase {

    private final BaseScheduleRepository baseScheduleRepository;
    private final AcademicPeriodRepository academicPeriodRepository;

    public ListBaseSchedulesByAcademicPeriodUseCase(
            BaseScheduleRepository baseScheduleRepository,
            AcademicPeriodRepository academicPeriodRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional(readOnly = true)
    public List<BaseScheduleResponse> execute(UUID academicPeriodUuid) {
        var academicPeriodId = AcademicPeriodId.from(academicPeriodUuid);
        academicPeriodRepository.findById(academicPeriodId)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(academicPeriodUuid));

        return baseScheduleRepository.findAllByAcademicPeriodId(academicPeriodId)
            .stream()
            .map(BaseScheduleResponse::from)
            .toList();
    }
}
