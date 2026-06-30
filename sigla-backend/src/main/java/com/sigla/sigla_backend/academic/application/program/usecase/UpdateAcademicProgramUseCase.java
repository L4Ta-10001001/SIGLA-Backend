package com.sigla.sigla_backend.academic.application.program.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.program.command.UpdateAcademicProgramCommand;
import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.FacultyRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramName;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;

@Service
public class UpdateAcademicProgramUseCase {

    private final AcademicProgramRepository academicProgramRepository;
    private final FacultyRepository facultyRepository;

    public UpdateAcademicProgramUseCase(
            AcademicProgramRepository academicProgramRepository,
            FacultyRepository facultyRepository) {
        this.academicProgramRepository = academicProgramRepository;
        this.facultyRepository = facultyRepository;
    }

    @Transactional
    public AcademicProgramResponse execute(UpdateAcademicProgramCommand command) {
        var academicProgramId = AcademicProgramId.from(command.id());
        var facultyId = FacultyId.from(command.facultyId());
        var programName = AcademicProgramName.of(command.name());

        facultyRepository.findById(facultyId)
            .orElseThrow(() -> new FacultyNotFoundException(command.facultyId()));

        if (academicProgramRepository.existsByFacultyIdAndNameExcludingId(facultyId, programName.value(), academicProgramId)) {
            throw new AcademicProgramAlreadyExistsException(programName.value());
        }

        var academicProgram = academicProgramRepository.findById(academicProgramId)
            .orElseThrow(() -> new AcademicProgramNotFoundException(command.id()));

        academicProgram.update(facultyId, programName.value());

        return AcademicProgramResponse.from(academicProgramRepository.save(academicProgram));
    }
}
