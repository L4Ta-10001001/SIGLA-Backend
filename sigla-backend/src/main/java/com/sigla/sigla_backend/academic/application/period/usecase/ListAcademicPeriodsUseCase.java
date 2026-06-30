package com.sigla.sigla_backend.academic.application.period.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;

@Service
public class ListAcademicPeriodsUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public ListAcademicPeriodsUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional(readOnly = true)
    public List<AcademicPeriodResponse> execute() {
        return academicPeriodRepository.findAll()
            .stream()
            .map(AcademicPeriodResponse::from)
            .toList();
    }
}
