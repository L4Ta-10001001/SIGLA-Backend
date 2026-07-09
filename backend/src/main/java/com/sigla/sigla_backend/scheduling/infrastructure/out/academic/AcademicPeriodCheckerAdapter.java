package com.sigla.sigla_backend.scheduling.infrastructure.out.academic;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.scheduling.domain.service.AcademicPeriodChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.AcademicPeriodDateRange;

@Component
public class AcademicPeriodCheckerAdapter implements AcademicPeriodChecker {

    private final AcademicPeriodRepository academicPeriodRepository;

    public AcademicPeriodCheckerAdapter(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Override
    public boolean existsAcademicPeriod(AcademicPeriodId academicPeriodId) {
        return academicPeriodRepository.findById(academicPeriodId).isPresent();
    }

    @Override
    public Optional<AcademicPeriodDateRange> findDateRange(AcademicPeriodId academicPeriodId) {
        return academicPeriodRepository.findById(academicPeriodId)
                .map(academicPeriod -> AcademicPeriodDateRange.of(
                        academicPeriod.startDate(),
                        academicPeriod.endDate()
                ));
    }
}
