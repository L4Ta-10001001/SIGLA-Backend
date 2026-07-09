package com.sigla.sigla_backend.laboratory.infrastructure.out.academic;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.laboratory.domain.service.FacultyChecker;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;

@Component
public class AcademicFacultyCheckerAdapter implements FacultyChecker {

    private final FacultyRepository facultyRepository;

    public AcademicFacultyCheckerAdapter(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Override
    public boolean existsFaculty(FacultyId facultyId) {
        var academicFacultyId = com.sigla.sigla_backend.academic.domain.valueobject.FacultyId.from(
                facultyId.value());

        return facultyRepository.findById(academicFacultyId).isPresent();
    }
}
