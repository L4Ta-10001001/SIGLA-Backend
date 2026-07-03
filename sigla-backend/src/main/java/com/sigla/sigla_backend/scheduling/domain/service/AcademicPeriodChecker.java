package com.sigla.sigla_backend.scheduling.domain.service;

import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.AcademicPeriodDateRange;

public interface AcademicPeriodChecker {

    boolean existsAcademicPeriod(AcademicPeriodId academicPeriodId);

    Optional<AcademicPeriodDateRange> findDateRange(AcademicPeriodId academicPeriodId);
}
