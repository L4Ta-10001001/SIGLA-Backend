package com.sigla.sigla_backend.scheduling.domain.service;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

public interface AcademicPeriodChecker {

    boolean existsAcademicPeriod(AcademicPeriodId academicPeriodId);
}
