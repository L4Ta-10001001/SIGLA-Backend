package com.sigla.sigla_backend.incident.infrastructure.out.equipment;

import com.sigla.sigla_backend.incident.domain.service.EquipmentChecker;
import com.sigla.sigla_backend.incident.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import org.springframework.stereotype.Component;

@Component
public class IncidentEquipmentModuleCheckerAdapter implements EquipmentChecker {

    private final EquipmentRepository equipmentRepository;

    public IncidentEquipmentModuleCheckerAdapter(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    @Override
    public boolean existsEquipment(EquipmentId equipmentId) {
        var equipmentDomainId = com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId.of(
                equipmentId.value());

        return equipmentRepository.findById(equipmentDomainId).isPresent();
    }

    @Override
    public boolean belongsToLaboratory(EquipmentId equipmentId, LaboratoryId laboratoryId) {
        var equipmentDomainId = com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId.of(
                equipmentId.value());

        return equipmentRepository.findById(equipmentDomainId)
                .map(equipment -> equipment.laboratoryId().value().equals(laboratoryId.value()))
                .orElse(false);
    }
}
