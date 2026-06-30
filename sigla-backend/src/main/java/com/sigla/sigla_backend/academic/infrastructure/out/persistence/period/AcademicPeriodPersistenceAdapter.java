package com.sigla.sigla_backend.academic.infrastructure.out.persistence.period;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.model.AcademicPeriod;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodStatus;

@Repository
public class AcademicPeriodPersistenceAdapter implements AcademicPeriodRepository {

    private final AcademicPeriodJpaRepository academicPeriodJpaRepository;

    public AcademicPeriodPersistenceAdapter(AcademicPeriodJpaRepository academicPeriodJpaRepository) {
        this.academicPeriodJpaRepository = academicPeriodJpaRepository;
    }

    @Override
    public AcademicPeriod save(AcademicPeriod academicPeriod) {
        var entity = academicPeriodJpaRepository.save(AcademicPeriodPersistenceMapper.toJpaEntity(academicPeriod));
        return AcademicPeriodPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<AcademicPeriod> findById(AcademicPeriodId id) {
        return academicPeriodJpaRepository.findById(id.value())
            .map(AcademicPeriodPersistenceMapper::toDomain);
    }

    @Override
    public Optional<AcademicPeriod> findActive() {
        return academicPeriodJpaRepository.findByStatus(AcademicPeriodStatus.ACTIVE)
            .map(AcademicPeriodPersistenceMapper::toDomain);
    }

    @Override
    public List<AcademicPeriod> findAll() {
        return academicPeriodJpaRepository.findAll()
            .stream()
            .map(AcademicPeriodPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(AcademicPeriod::startDate).reversed())
            .toList();
    }

    @Override
    public boolean existsByName(String name) {
        return academicPeriodJpaRepository.existsByNameIgnoreCase(name);
    }

    @Override
    public boolean existsByNameExcludingId(String name, AcademicPeriodId excludedId) {
        return academicPeriodJpaRepository.existsByNameIgnoreCaseAndIdNot(name, excludedId.value());
    }

    @Override
    public boolean existsActive() {
        return academicPeriodJpaRepository.existsByStatus(AcademicPeriodStatus.ACTIVE);
    }

    @Override
    public boolean existsActiveExcludingId(AcademicPeriodId excludedId) {
        return academicPeriodJpaRepository.existsByStatusAndIdNot(AcademicPeriodStatus.ACTIVE, excludedId.value());
    }

    @Override
    public void deleteById(AcademicPeriodId id) {
        academicPeriodJpaRepository.deleteById(id.value());
    }
}
