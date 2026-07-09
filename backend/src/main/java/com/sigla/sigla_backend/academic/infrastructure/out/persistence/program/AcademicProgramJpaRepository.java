package com.sigla.sigla_backend.academic.infrastructure.out.persistence.program;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AcademicProgramJpaRepository extends JpaRepository<AcademicProgramJpaEntity, UUID> {

    List<AcademicProgramJpaEntity> findAllByFacultyId(UUID facultyId);

    boolean existsByFacultyIdAndNameIgnoreCase(UUID facultyId, String name);

    boolean existsByFacultyIdAndNameIgnoreCaseAndIdNot(UUID facultyId, String name, UUID id);

    @Query(value = "SELECT EXISTS (SELECT 1 FROM subjects WHERE academic_program_id = :academicProgramId)", nativeQuery = true)
    boolean existsAssociatedSubjectByAcademicProgramId(@Param("academicProgramId") UUID academicProgramId);
}
