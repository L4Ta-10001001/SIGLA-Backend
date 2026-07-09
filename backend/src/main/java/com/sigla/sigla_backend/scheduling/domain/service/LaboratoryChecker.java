package com.sigla.sigla_backend.scheduling.domain.service;

import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;

public interface LaboratoryChecker {

    boolean existsActiveLaboratory(LaboratoryId laboratoryId);
}
