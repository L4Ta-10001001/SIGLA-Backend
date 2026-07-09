package com.sigla.sigla_backend.academic.application.period.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.command.UpdateAcademicPeriodCommand;
import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.ActiveAcademicPeriodAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodName;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodStatus;

@Service
public class UpdateAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public UpdateAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional
    public AcademicPeriodResponse execute(UpdateAcademicPeriodCommand command) {
        var periodId = AcademicPeriodId.from(command.id());
        var periodName = AcademicPeriodName.of(command.name());
        var periodStatus = AcademicPeriodStatus.from(command.status());
        var academicPeriod = academicPeriodRepository.findById(periodId)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(command.id()));

        if (academicPeriodRepository.existsByNameExcludingId(periodName.value(), periodId)) {
            throw new AcademicPeriodAlreadyExistsException(periodName.value());
        }

        if (periodStatus == AcademicPeriodStatus.ACTIVE && academicPeriodRepository.existsActiveExcludingId(periodId)) {
            throw new ActiveAcademicPeriodAlreadyExistsException();
        }

        academicPeriod.update(periodName.value(), command.startDate(), command.endDate(), periodStatus);
        return AcademicPeriodResponse.from(academicPeriodRepository.save(academicPeriod));
    }
}
