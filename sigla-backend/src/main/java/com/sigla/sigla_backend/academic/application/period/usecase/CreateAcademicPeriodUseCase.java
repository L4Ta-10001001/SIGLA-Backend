package com.sigla.sigla_backend.academic.application.period.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.period.command.CreateAcademicPeriodCommand;
import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.ActiveAcademicPeriodAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.model.AcademicPeriod;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodName;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodStatus;

@Service
public class CreateAcademicPeriodUseCase {

    private final AcademicPeriodRepository academicPeriodRepository;

    public CreateAcademicPeriodUseCase(AcademicPeriodRepository academicPeriodRepository) {
        this.academicPeriodRepository = academicPeriodRepository;
    }

    @Transactional
    public AcademicPeriodResponse execute(CreateAcademicPeriodCommand command) {
        var periodName = AcademicPeriodName.of(command.name());
        var periodStatus = AcademicPeriodStatus.from(command.status());

        if (academicPeriodRepository.existsByName(periodName.value())) {
            throw new AcademicPeriodAlreadyExistsException(periodName.value());
        }

        if (periodStatus == AcademicPeriodStatus.ACTIVE && academicPeriodRepository.existsActive()) {
            throw new ActiveAcademicPeriodAlreadyExistsException();
        }

        var academicPeriod = AcademicPeriod.create(
            periodName.value(),
            command.startDate(),
            command.endDate(),
            periodStatus
        );

        return AcademicPeriodResponse.from(academicPeriodRepository.save(academicPeriod));
    }
}
