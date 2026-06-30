package com.sigla.sigla_backend.academic.application.period.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

@Service
public class GetAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public GetAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional(readOnly = true)
    public AcademicPeriodResponse execute(UUID id) {
        return academicPeriodRepository.findById(AcademicPeriodId.from(id))
            .map(AcademicPeriodResponse::from)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(id));
    }
}
