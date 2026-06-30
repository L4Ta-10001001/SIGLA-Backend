package com.sigla.sigla_backend.academic.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.model.AcademicPeriod;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

public interface AcademicPeriodRepository {

    AcademicPeriod save(AcademicPeriod academicPeriod);

    Optional<AcademicPeriod> findById(AcademicPeriodId id);

    Optional<AcademicPeriod> findActive();

    List<AcademicPeriod> findAll();

    boolean existsByName(String name);

    boolean existsByNameExcludingId(String name, AcademicPeriodId excludedId);

    boolean existsActive();

    boolean existsActiveExcludingId(AcademicPeriodId excludedId);

    void deleteById(AcademicPeriodId id);
}
