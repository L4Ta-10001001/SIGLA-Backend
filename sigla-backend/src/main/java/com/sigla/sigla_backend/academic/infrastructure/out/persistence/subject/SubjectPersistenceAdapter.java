package com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.model.Subject;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

@Repository
public class SubjectPersistenceAdapter implements SubjectRepository {

    private final SubjectJpaRepository subjectJpaRepository;

    public SubjectPersistenceAdapter(SubjectJpaRepository subjectJpaRepository) {
        this.subjectJpaRepository = subjectJpaRepository;
    }

    @Override
    public Subject save(Subject subject) {
        var entity = subjectJpaRepository.save(SubjectPersistenceMapper.toJpaEntity(subject));
        return SubjectPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<Subject> findById(SubjectId id) {
        return subjectJpaRepository.findById(id.value())
            .map(SubjectPersistenceMapper::toDomain);
    }

    @Override
    public List<Subject> findAll() {
        return subjectJpaRepository.findAll()
            .stream()
            .map(SubjectPersistenceMapper::toDomain)
            .sorted(Comparator.comparing((Subject subject) -> subject.semester().value())
                .thenComparing(subject -> subject.name().value()))
            .toList();
    }

    @Override
    public List<Subject> findAllByAcademicProgramId(AcademicProgramId academicProgramId) {
        return subjectJpaRepository.findAllByAcademicProgramId(academicProgramId.value())
            .stream()
            .map(SubjectPersistenceMapper::toDomain)
            .sorted(Comparator.comparing((Subject subject) -> subject.semester().value())
                .thenComparing(subject -> subject.name().value()))
            .toList();
    }

    @Override
    public boolean existsByAcademicProgramIdAndName(AcademicProgramId academicProgramId, String name) {
        return subjectJpaRepository.existsByAcademicProgramIdAndNameIgnoreCase(academicProgramId.value(), name);
    }

    @Override
    public boolean existsByAcademicProgramIdAndNameExcludingId(
            AcademicProgramId academicProgramId,
            String name,
            SubjectId excludedId) {
        return subjectJpaRepository.existsByAcademicProgramIdAndNameIgnoreCaseAndIdNot(
            academicProgramId.value(),
            name,
            excludedId.value()
        );
    }

    @Override
    public boolean hasAssociatedSchedulesOrSessions(SubjectId subjectId) {
        return false;
    }

    @Override
    public void deleteById(SubjectId id) {
        subjectJpaRepository.deleteById(id.value());
    }
}
