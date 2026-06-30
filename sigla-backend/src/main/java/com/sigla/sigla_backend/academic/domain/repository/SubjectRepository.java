package com.sigla.sigla_backend.academic.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.model.Subject;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

public interface SubjectRepository {

    Subject save(Subject subject);

    Optional<Subject> findById(SubjectId id);

    List<Subject> findAll();

    List<Subject> findAllByAcademicProgramId(AcademicProgramId academicProgramId);

    boolean existsByAcademicProgramIdAndName(AcademicProgramId academicProgramId, String name);

    boolean existsByAcademicProgramIdAndNameExcludingId(AcademicProgramId academicProgramId, String name, SubjectId excludedId);

    boolean hasAssociatedSchedulesOrSessions(SubjectId subjectId);

    void deleteById(SubjectId id);
}
