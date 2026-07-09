package com.sigla.sigla_backend.academic.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramName;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class AcademicProgram {

    private final AcademicProgramId id;
    private FacultyId facultyId;
    private AcademicProgramName name;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private AcademicProgram(
            AcademicProgramId id,
            FacultyId facultyId,
            AcademicProgramName name,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la carrera es obligatorio");
        this.facultyId = Objects.requireNonNull(facultyId, "La facultad de la carrera es obligatoria");
        this.name = Objects.requireNonNull(name, "El nombre de la carrera es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la carrera es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la carrera es obligatoria");
    }

    public static AcademicProgram create(FacultyId facultyId, String name) {
        var now = DomainTimestamp.now();
        return new AcademicProgram(AcademicProgramId.newId(), facultyId, AcademicProgramName.of(name), now, now);
    }

    public static AcademicProgram restore(
            AcademicProgramId id,
            FacultyId facultyId,
            String name,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new AcademicProgram(id, facultyId, AcademicProgramName.of(name), createdAt, updatedAt);
    }

    public void update(FacultyId newFacultyId, String newName) {
        this.facultyId = Objects.requireNonNull(newFacultyId, "La facultad de la carrera es obligatoria");
        this.name = AcademicProgramName.of(newName);
        this.updatedAt = DomainTimestamp.now();
    }

    public AcademicProgramId id() {
        return id;
    }

    public FacultyId facultyId() {
        return facultyId;
    }

    public AcademicProgramName name() {
        return name;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
