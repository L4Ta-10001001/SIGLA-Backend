package com.sigla.sigla_backend.academic.application.period.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.ActiveAcademicPeriodAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

@Service
public class ActivateAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public ActivateAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional
    public AcademicPeriodResponse execute(UUID id) {
        AcademicPeriodId periodId = AcademicPeriodId.from(id);
        var academicPeriod = academicPeriodRepository.findById(periodId)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(id));

        if (academicPeriodRepository.existsActiveExcludingId(periodId)) {
            throw new ActiveAcademicPeriodAlreadyExistsException();
        }

        academicPeriod.activate();
        return AcademicPeriodResponse.from(academicPeriodRepository.save(academicPeriod));
    }
}
