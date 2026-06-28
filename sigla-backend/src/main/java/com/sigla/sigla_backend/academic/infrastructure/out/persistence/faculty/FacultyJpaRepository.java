package com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyJpaRepository extends JpaRepository<FacultyJpaEntity, UUID> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);
}
