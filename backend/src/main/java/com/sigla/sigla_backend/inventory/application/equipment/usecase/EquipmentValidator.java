package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationAlreadyAssignedException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotValidException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.inventory.domain.service.WorkstationChecker;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EquipmentValidator {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentCategoryRepository categoryRepository;
    private final LaboratoryChecker laboratoryChecker;
    private final WorkstationChecker workstationChecker;

    public EquipmentValidator(EquipmentRepository equipmentRepository, EquipmentCategoryRepository categoryRepository,
                              LaboratoryChecker laboratoryChecker,
                              WorkstationChecker workstationChecker) {
        this.equipmentRepository = equipmentRepository;
        this.categoryRepository = categoryRepository;
        this.laboratoryChecker = laboratoryChecker;
        this.workstationChecker = workstationChecker;
    }

    public void validateLaboratory(LaboratoryId laboratoryId) {
        if (!laboratoryChecker.existsLaboratory(laboratoryId)) {
            throw new LaboratoryNotValidException(laboratoryId.value());
        }
    }

    public EquipmentCategoryId validateCategory(UUID categoryUuid) {
        var categoryId = EquipmentCategoryId.of(categoryUuid);
        if (categoryRepository.findById(categoryId).isEmpty()) {
            throw new EquipmentCategoryNotValidException(categoryUuid);
        }

        return categoryId;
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

    public void validateAvailableWorkstation(WorkstationId workstationId) {
        if (workstationId != null && equipmentRepository.existsByWorkstationId(workstationId)) {
            throw new WorkstationAlreadyAssignedException(workstationId.value());
        }
    }

    public void validateAvailableWorkstationExcludingEquipment(WorkstationId workstationId, EquipmentId equipmentId) {
        if (workstationId != null && equipmentRepository.existsByWorkstationIdExcludingId(workstationId, equipmentId)) {
            throw new WorkstationAlreadyAssignedException(workstationId.value());
        }
    }
}
