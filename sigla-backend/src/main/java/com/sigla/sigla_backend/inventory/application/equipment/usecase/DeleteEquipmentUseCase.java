package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteEquipmentUseCase {

    private final EquipmentRepository repository;

    public DeleteEquipmentUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var equipmentId = EquipmentId.of(id);
        if (repository.findById(equipmentId).isEmpty()) {
            throw new EquipmentNotFoundException(id.toString());
        }

        repository.deleteById(equipmentId);
    }
}
