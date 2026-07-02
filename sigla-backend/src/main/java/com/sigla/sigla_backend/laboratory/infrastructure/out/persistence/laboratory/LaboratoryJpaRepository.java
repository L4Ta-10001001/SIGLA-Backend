package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LaboratoryJpaRepository extends JpaRepository<LaboratoryJpaEntity, UUID> {

    Optional<LaboratoryJpaEntity> findByCode(String code);
    boolean existsByCode(String code);
    List<LaboratoryJpaEntity> findByFacultyId(UUID facultyId);
    List<LaboratoryJpaEntity> findByStatus(LaboratoryStatus status);
    List<LaboratoryJpaEntity> findByType(LaboratoryType type);
}
