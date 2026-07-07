package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.domain.exception.EquipmentDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.incident.domain.exception.EquipmentNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.WorkstationDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.incident.domain.exception.WorkstationNotValidException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.service.EquipmentChecker;
import com.sigla.sigla_backend.incident.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.incident.domain.service.WorkstationChecker;
import com.sigla.sigla_backend.incident.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.incident.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class IncidentValidator {

    private final IncidentTypeRepository typeRepository;
    private final LaboratoryChecker laboratoryChecker;
    private final EquipmentChecker equipmentChecker;
    private final WorkstationChecker workstationChecker;

    public IncidentValidator(IncidentTypeRepository typeRepository, LaboratoryChecker laboratoryChecker,
                             EquipmentChecker equipmentChecker, WorkstationChecker workstationChecker) {
        this.typeRepository = typeRepository;
        this.laboratoryChecker = laboratoryChecker;
        this.equipmentChecker = equipmentChecker;
        this.workstationChecker = workstationChecker;
    }

    public void validateLaboratory(LaboratoryId laboratoryId) {
        if (!laboratoryChecker.existsLaboratory(laboratoryId)) {
            throw new LaboratoryNotValidException(laboratoryId.value());
        }
    }

    public IncidentTypeId validateType(UUID typeUuid) {
        var typeId = IncidentTypeId.of(typeUuid);
        if (typeRepository.findById(typeId).isEmpty()) {
            throw new IncidentTypeNotValidException(typeUuid);
        }

        return typeId;
    }

    public EquipmentId validateEquipment(UUID equipmentUuid, LaboratoryId laboratoryId) {
        if (equipmentUuid == null) {
            return null;
        }

        var equipmentId = EquipmentId.of(equipmentUuid);
        if (!equipmentChecker.existsEquipment(equipmentId)) {
            throw new EquipmentNotValidException(equipmentUuid);
        }
        if (!equipmentChecker.belongsToLaboratory(equipmentId, laboratoryId)) {
            throw new EquipmentDoesNotBelongToLaboratoryException(equipmentUuid, laboratoryId.value());
        }

        return equipmentId;
    }

    public WorkstationId validateWorkstation(UUID workstationUuid, LaboratoryId laboratoryId) {
        if (workstationUuid == null) {
            return null;
        }

        var workstationId = WorkstationId.of(workstationUuid);
        if (!workstationChecker.existsWorkstation(workstationId)) {
            throw new WorkstationNotValidException(workstationUuid);
        }
        if (!workstationChecker.belongsToLaboratory(workstationId, laboratoryId)) {
            throw new WorkstationDoesNotBelongToLaboratoryException(workstationUuid, laboratoryId.value());
        }

        return workstationId;
    }
}
