package com.sigla.sigla_backend.academic.infrastructure.out.persistence.program;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademicProgramJpaRepository extends JpaRepository<AcademicProgramJpaEntity, UUID> {

    List<AcademicProgramJpaEntity> findAllByFacultyId(UUID facultyId);

    boolean existsByFacultyIdAndNameIgnoreCase(UUID facultyId, String name);

    boolean existsByFacultyIdAndNameIgnoreCaseAndIdNot(UUID facultyId, String name, UUID id);
}
