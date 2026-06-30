package com.sigla.sigla_backend.academic.application.program.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.program.command.CreateAcademicProgramCommand;
import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.model.AcademicProgram;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramName;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Service
public class CreateAcademicProgramUseCase {

    private final AcademicProgramRepository academicProgramRepository;
    private final FacultyRepository facultyRepository;

    public CreateAcademicProgramUseCase(
            AcademicProgramRepository academicProgramRepository,
            FacultyRepository facultyRepository) {
        this.academicProgramRepository = academicProgramRepository;
        this.facultyRepository = facultyRepository;
    }

    @Transactional
    public AcademicProgramResponse execute(CreateAcademicProgramCommand command) {
        var facultyId = FacultyId.from(command.facultyId());
        var programName = AcademicProgramName.of(command.name());

        facultyRepository.findById(facultyId)
            .orElseThrow(() -> new FacultyNotFoundException(command.facultyId()));

        if (academicProgramRepository.existsByFacultyIdAndName(facultyId, programName.value())) {
            throw new AcademicProgramAlreadyExistsException(programName.value());
        }

        var academicProgram = AcademicProgram.create(facultyId, programName.value());
        return AcademicProgramResponse.from(academicProgramRepository.save(academicProgram));
    }
}
