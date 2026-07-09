package com.sigla.sigla_backend.academic.application.program.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Service
public class ListAcademicProgramsByFacultyUseCase {

    private final AcademicProgramRepository academicProgramRepository;
    private final FacultyRepository facultyRepository;

    public ListAcademicProgramsByFacultyUseCase(
            AcademicProgramRepository academicProgramRepository,
            FacultyRepository facultyRepository) {
        this.academicProgramRepository = academicProgramRepository;
        this.facultyRepository = facultyRepository;
    }

    @Transactional(readOnly = true)
    public List<AcademicProgramResponse> execute(UUID facultyIdValue) {
        var facultyId = FacultyId.from(facultyIdValue);

        facultyRepository.findById(facultyId)
            .orElseThrow(() -> new FacultyNotFoundException(facultyIdValue));

        return academicProgramRepository.findAllByFacultyId(facultyId)
            .stream()
            .map(AcademicProgramResponse::from)
            .toList();
    }
}
