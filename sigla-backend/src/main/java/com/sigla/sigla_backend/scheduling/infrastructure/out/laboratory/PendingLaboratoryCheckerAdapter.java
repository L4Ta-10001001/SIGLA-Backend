package com.sigla.sigla_backend.scheduling.infrastructure.out.laboratory;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.scheduling.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;

@Component
public class PendingLaboratoryCheckerAdapter implements LaboratoryChecker {

    @Override
    public boolean existsActiveLaboratory(LaboratoryId laboratoryId) {
        return true;
    }
}
