package com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FacultyJpaRepository extends JpaRepository<FacultyJpaEntity, UUID> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);

    @Query(value = "SELECT EXISTS (SELECT 1 FROM academic_programs WHERE faculty_id = :facultyId)", nativeQuery = true)
    boolean existsAssociatedProgramByFacultyId(@Param("facultyId") UUID facultyId);
}
