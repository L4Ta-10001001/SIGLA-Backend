package com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectJpaRepository extends JpaRepository<SubjectJpaEntity, UUID> {

    List<SubjectJpaEntity> findAllByAcademicProgramId(UUID academicProgramId);

    boolean existsByAcademicProgramIdAndNameIgnoreCase(UUID academicProgramId, String name);

    boolean existsByAcademicProgramIdAndNameIgnoreCaseAndIdNot(UUID academicProgramId, String name, UUID id);
}
