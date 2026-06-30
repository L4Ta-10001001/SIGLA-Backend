package com.sigla.sigla_backend.academic.application.period.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;

@Service
public class GetActiveAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public GetActiveAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional(readOnly = true)
    public AcademicPeriodResponse execute() {
        return academicPeriodRepository.findActive()
            .map(AcademicPeriodResponse::from)
            .orElse(null);
    }
}
