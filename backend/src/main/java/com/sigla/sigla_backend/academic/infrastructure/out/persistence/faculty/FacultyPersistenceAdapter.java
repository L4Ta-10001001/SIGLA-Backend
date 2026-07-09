package com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.model.Faculty;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Repository
public class FacultyPersistenceAdapter implements FacultyRepository {

    private final FacultyJpaRepository facultyJpaRepository;

    public FacultyPersistenceAdapter(FacultyJpaRepository facultyJpaRepository) {
        this.facultyJpaRepository = facultyJpaRepository;
    }

    @Override
    public Faculty save(Faculty faculty) {
        FacultyJpaEntity entity = facultyJpaRepository.save(FacultyPersistenceMapper.toJpaEntity(faculty));
        return FacultyPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<Faculty> findById(FacultyId id) {
        return facultyJpaRepository.findById(id.value())
            .map(FacultyPersistenceMapper::toDomain);
    }

    @Override
    public List<Faculty> findAll() {
        return facultyJpaRepository.findAll()
            .stream()
            .map(FacultyPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(faculty -> faculty.name().value()))
            .toList();
    }

    @Override
    public boolean existsByName(String name) {
        return facultyJpaRepository.existsByNameIgnoreCase(name);
    }

    @Override
    public boolean existsByNameExcludingId(String name, FacultyId excludedId) {
        return facultyJpaRepository.existsByNameIgnoreCaseAndIdNot(name, excludedId.value());
    }

    @Override
    public boolean hasAssociatedPrograms(FacultyId facultyId) {
        return facultyJpaRepository.existsAssociatedProgramByFacultyId(facultyId.value());
    }

    @Override
    public void deleteById(FacultyId id) {
        facultyJpaRepository.deleteById(id.value());
    }
}
