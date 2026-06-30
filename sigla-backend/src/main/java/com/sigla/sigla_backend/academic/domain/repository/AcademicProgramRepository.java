package com.sigla.sigla_backend.academic.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.model.AcademicProgram;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

public interface AcademicProgramRepository {

    AcademicProgram save(AcademicProgram academicProgram);

    Optional<AcademicProgram> findById(AcademicProgramId id);

    List<AcademicProgram> findAll();

    List<AcademicProgram> findAllByFacultyId(FacultyId facultyId);

    boolean existsByFacultyIdAndName(FacultyId facultyId, String name);

    boolean existsByFacultyIdAndNameExcludingId(FacultyId facultyId, String name, AcademicProgramId excludedId);

    boolean hasAssociatedSubjects(AcademicProgramId academicProgramId);

    void deleteById(AcademicProgramId id);
}
