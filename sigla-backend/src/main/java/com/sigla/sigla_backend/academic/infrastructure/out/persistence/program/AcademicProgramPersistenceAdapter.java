package com.sigla.sigla_backend.academic.infrastructure.out.persistence.program;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.model.AcademicProgram;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Repository
public class AcademicProgramPersistenceAdapter implements AcademicProgramRepository {

    private final AcademicProgramJpaRepository academicProgramJpaRepository;

    public AcademicProgramPersistenceAdapter(AcademicProgramJpaRepository academicProgramJpaRepository) {
        this.academicProgramJpaRepository = academicProgramJpaRepository;
    }

    @Override
    public AcademicProgram save(AcademicProgram academicProgram) {
        var entity = academicProgramJpaRepository.save(AcademicProgramPersistenceMapper.toJpaEntity(academicProgram));
        return AcademicProgramPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<AcademicProgram> findById(AcademicProgramId id) {
        return academicProgramJpaRepository.findById(id.value())
            .map(AcademicProgramPersistenceMapper::toDomain);
    }

    @Override
    public List<AcademicProgram> findAll() {
        return academicProgramJpaRepository.findAll()
            .stream()
            .map(AcademicProgramPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(academicProgram -> academicProgram.name().value()))
            .toList();
    }

    @Override
    public List<AcademicProgram> findAllByFacultyId(FacultyId facultyId) {
        return academicProgramJpaRepository.findAllByFacultyId(facultyId.value())
            .stream()
            .map(AcademicProgramPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(academicProgram -> academicProgram.name().value()))
            .toList();
    }

    @Override
    public boolean existsByFacultyIdAndName(FacultyId facultyId, String name) {
        return academicProgramJpaRepository.existsByFacultyIdAndNameIgnoreCase(facultyId.value(), name);
    }

    @Override
    public boolean existsByFacultyIdAndNameExcludingId(FacultyId facultyId, String name, AcademicProgramId excludedId) {
        return academicProgramJpaRepository.existsByFacultyIdAndNameIgnoreCaseAndIdNot(
            facultyId.value(),
            name,
            excludedId.value()
        );
    }

    @Override
    public boolean hasAssociatedSubjects(AcademicProgramId academicProgramId) {
        return academicProgramJpaRepository.existsAssociatedSubjectByAcademicProgramId(academicProgramId.value());
    }

    @Override
    public void deleteById(AcademicProgramId id) {
        academicProgramJpaRepository.deleteById(id.value());
    }
}
