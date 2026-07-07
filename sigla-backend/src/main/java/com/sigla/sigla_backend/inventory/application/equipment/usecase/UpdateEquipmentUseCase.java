package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.command.UpdateEquipmentCommand;
import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateEquipmentUseCase {

    private final EquipmentRepository repository;
    private final EquipmentValidator validator;

    public UpdateEquipmentUseCase(EquipmentRepository repository, EquipmentValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public EquipmentResponse execute(UpdateEquipmentCommand command) {
        var equipmentId = EquipmentId.of(command.id());
        var equipment = repository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotFoundException(command.id().toString()));

        if (repository.existsByCodeExcludingId(new EquipmentCode(command.code()), equipmentId)) {
            throw new EquipmentAlreadyExistsException(command.code());
        }

        var laboratoryId = LaboratoryId.of(command.laboratoryId());
        validator.validateLaboratory(laboratoryId);
        var categoryId = validator.validateCategory(command.categoryId());
        var workstationId = validator.validateWorkstation(command.workstationId(), laboratoryId);
        validator.validateAvailableWorkstationExcludingEquipment(workstationId, equipmentId);

        equipment.update(laboratoryId, workstationId, categoryId, command.code(), command.name());
        return EquipmentResponse.from(repository.save(equipment));
    }
}
