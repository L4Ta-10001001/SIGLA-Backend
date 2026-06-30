package com.sigla.sigla_backend.academic.application.subject.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.subject.command.CreateSubjectCommand;
import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicProgramNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.SubjectAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.model.Subject;
import com.sigla.sigla_backend.academic.domain.repository.AcademicProgramRepository;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.Semester;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectName;

@Service
public class CreateSubjectUseCase {

    private final SubjectRepository subjectRepository;
    private final AcademicProgramRepository academicProgramRepository;

    public CreateSubjectUseCase(
            SubjectRepository subjectRepository,
            AcademicProgramRepository academicProgramRepository) {
        this.subjectRepository = subjectRepository;
        this.academicProgramRepository = academicProgramRepository;
    }

    @Transactional
    public SubjectResponse execute(CreateSubjectCommand command) {
        var academicProgramId = AcademicProgramId.from(command.academicProgramId());
        var subjectName = SubjectName.of(command.name());
        var semester = Semester.of(command.semester());

        academicProgramRepository.findById(academicProgramId)
            .orElseThrow(() -> new AcademicProgramNotFoundException(command.academicProgramId()));

        if (subjectRepository.existsByAcademicProgramIdAndName(academicProgramId, subjectName.value())) {
            throw new SubjectAlreadyExistsException(subjectName.value());
        }

        var subject = Subject.create(academicProgramId, subjectName.value(), semester.value());
        return SubjectResponse.from(subjectRepository.save(subject));
    }
}
