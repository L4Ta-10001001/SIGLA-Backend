package com.sigla.sigla_backend.academic.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.model.Faculty;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

public interface FacultyRepository {

    Faculty save(Faculty faculty);

    Optional<Faculty> findById(FacultyId id);

    List<Faculty> findAll();

    boolean existsByName(String name);

    boolean existsByNameExcludingId(String name, FacultyId excludedId);

    boolean hasAssociatedPrograms(FacultyId facultyId);

    void deleteById(FacultyId id);
}
