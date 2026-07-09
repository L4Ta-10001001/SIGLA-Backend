package com.sigla.sigla_backend.academic.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.Semester;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectName;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class Subject {

    private final SubjectId id;
    private AcademicProgramId academicProgramId;
    private SubjectName name;
    private Semester semester;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Subject(
            SubjectId id,
            AcademicProgramId academicProgramId,
            SubjectName name,
            Semester semester,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la materia es obligatorio");
        this.academicProgramId = Objects.requireNonNull(academicProgramId, "La carrera de la materia es obligatoria");
        this.name = Objects.requireNonNull(name, "El nombre de la materia es obligatorio");
        this.semester = Objects.requireNonNull(semester, "El semestre de la materia es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la materia es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la materia es obligatoria");
    }

    public static Subject create(AcademicProgramId academicProgramId, String name, Integer semester) {
        var now = DomainTimestamp.now();
        return new Subject(SubjectId.newId(), academicProgramId, SubjectName.of(name), Semester.of(semester), now, now);
    }

    public static Subject restore(
            SubjectId id,
            AcademicProgramId academicProgramId,
            String name,
            Integer semester,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new Subject(id, academicProgramId, SubjectName.of(name), Semester.of(semester), createdAt, updatedAt);
    }

    public void update(AcademicProgramId newAcademicProgramId, String newName, Integer newSemester) {
        this.academicProgramId = Objects.requireNonNull(newAcademicProgramId, "La carrera de la materia es obligatoria");
        this.name = SubjectName.of(newName);
        this.semester = Semester.of(newSemester);
        this.updatedAt = DomainTimestamp.now();
    }

    public SubjectId id() {
        return id;
    }

    public AcademicProgramId academicProgramId() {
        return academicProgramId;
    }

    public SubjectName name() {
        return name;
    }

    public Semester semester() {
        return semester;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
