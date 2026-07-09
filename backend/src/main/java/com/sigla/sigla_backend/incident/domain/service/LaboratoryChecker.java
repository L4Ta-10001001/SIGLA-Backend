package com.sigla.sigla_backend.incident.domain.service;

import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;

public interface LaboratoryChecker {
    boolean existsLaboratory(LaboratoryId laboratoryId);
}
