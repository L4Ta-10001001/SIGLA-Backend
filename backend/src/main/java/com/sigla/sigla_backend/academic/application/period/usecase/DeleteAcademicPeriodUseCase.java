package com.sigla.sigla_backend.academic.application.period.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

@Service
public class DeleteAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public DeleteAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional
    public void execute(UUID id) {
        AcademicPeriodId academicPeriodId = AcademicPeriodId.from(id);

        academicPeriodRepository.findById(academicPeriodId)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(id));

        academicPeriodRepository.deleteById(academicPeriodId);
    }
}
