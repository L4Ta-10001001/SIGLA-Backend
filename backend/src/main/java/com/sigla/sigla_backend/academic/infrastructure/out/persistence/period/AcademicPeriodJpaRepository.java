package com.sigla.sigla_backend.academic.infrastructure.out.persistence.period;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodStatus;

public interface AcademicPeriodJpaRepository extends JpaRepository<AcademicPeriodJpaEntity, UUID> {

    Optional<AcademicPeriodJpaEntity> findByStatus(AcademicPeriodStatus status);

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);

    boolean existsByStatus(AcademicPeriodStatus status);

    boolean existsByStatusAndIdNot(AcademicPeriodStatus status, UUID id);
}
