package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.command.UpdateEquipmentStatusCommand;
import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateEquipmentStatusUseCase {

    private final EquipmentRepository repository;

    public UpdateEquipmentStatusUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public EquipmentResponse execute(UpdateEquipmentStatusCommand command) {
        var equipment = repository.findById(EquipmentId.of(command.id()))
                .orElseThrow(() -> new EquipmentNotFoundException(command.id().toString()));

        equipment.changeStatus(command.status());
        return EquipmentResponse.from(repository.save(equipment));
    }
}
