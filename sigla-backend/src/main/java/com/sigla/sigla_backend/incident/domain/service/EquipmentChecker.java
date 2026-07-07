package com.sigla.sigla_backend.incident.domain.service;

import com.sigla.sigla_backend.incident.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;

public interface EquipmentChecker {
    boolean existsEquipment(EquipmentId equipmentId);
    boolean belongsToLaboratory(EquipmentId equipmentId, LaboratoryId laboratoryId);
}
