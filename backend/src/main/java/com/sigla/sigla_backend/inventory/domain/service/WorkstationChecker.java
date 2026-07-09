package com.sigla.sigla_backend.inventory.domain.service;

import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;

public interface WorkstationChecker {
    boolean existsWorkstation(WorkstationId workstationId);
    boolean belongsToLaboratory(WorkstationId workstationId, LaboratoryId laboratoryId);
}
