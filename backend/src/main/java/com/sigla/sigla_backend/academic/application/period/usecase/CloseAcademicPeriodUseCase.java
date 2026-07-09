package com.sigla.sigla_backend.academic.application.period.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;

@Service
public class CloseAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public CloseAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional
    public AcademicPeriodResponse execute(UUID id) {
        var academicPeriod = academicPeriodRepository.findById(AcademicPeriodId.from(id))
            .orElseThrow(() -> new AcademicPeriodNotFoundException(id));

        academicPeriod.close();
        return AcademicPeriodResponse.from(academicPeriodRepository.save(academicPeriod));
    }
}
