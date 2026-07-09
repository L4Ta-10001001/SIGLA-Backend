package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListEquipmentUseCase {

    private final EquipmentRepository repository;

    public ListEquipmentUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> execute() {
        return repository.findAll().stream()
                .map(EquipmentResponse::from)
                .toList();
    }
}
