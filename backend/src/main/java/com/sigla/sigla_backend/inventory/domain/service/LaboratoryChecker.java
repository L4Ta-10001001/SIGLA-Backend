package com.sigla.sigla_backend.inventory.domain.service;

import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;

public interface LaboratoryChecker {
    boolean existsLaboratory(LaboratoryId laboratoryId);
    int getCapacity(LaboratoryId laboratoryId);
}
