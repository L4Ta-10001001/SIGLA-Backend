package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.command.CreateEquipmentCommand;
import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.model.Equipment;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateEquipmentUseCase {

    private final EquipmentRepository repository;
    private final EquipmentValidator validator;

    public CreateEquipmentUseCase(EquipmentRepository repository, EquipmentValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public EquipmentResponse execute(CreateEquipmentCommand command) {
        if (repository.existsByCode(new EquipmentCode(command.code()))) {
            throw new EquipmentAlreadyExistsException(command.code());
        }

        var laboratoryId = LaboratoryId.of(command.laboratoryId());
        validator.validateLaboratory(laboratoryId);
        var categoryId = validator.validateCategory(command.categoryId());
        var workstationId = validator.validateWorkstation(command.workstationId(), laboratoryId);
        validator.validateAvailableWorkstation(workstationId);

        var equipment = Equipment.create(
                laboratoryId,
                workstationId,
                categoryId,
                command.code(),
                command.name()
        );

        return EquipmentResponse.from(repository.save(equipment));
    }
}
