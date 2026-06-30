package com.sigla.sigla_backend.academic.application.subject.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.subject.command.UpdateSubjectCommand;
import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.SubjectAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.Semester;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectName;

@Service
public class UpdateSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final AcademicProgramRepository academicProgramRepository;

    public UpdateSubjectUseCase(
            SubjectRepository subjectRepository,
            AcademicProgramRepository academicProgramRepository) {
        this.subjectRepository = subjectRepository;
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional
    public SubjectResponse execute(UpdateSubjectCommand command) {
        var subjectId = SubjectId.from(command.id());
        var academicProgramId = AcademicProgramId.from(command.academicProgramId());
        var subjectName = SubjectName.of(command.name());
        var semester = Semester.of(command.semester());
        var subject = subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(command.id()));

        academicProgramRepository.findById(academicProgramId)
            .orElseThrow(() -> new AcademicProgramNotFoundException(command.academicProgramId()));

        if (subjectRepository.existsByAcademicProgramIdAndNameExcludingId(academicProgramId, subjectName.value(), subjectId)) {
            throw new SubjectAlreadyExistsException(subjectName.value());
        }

        subject.update(academicProgramId, subjectName.value(), semester.value());
        return SubjectResponse.from(subjectRepository.save(subject));
    }
}
