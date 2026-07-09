package com.sigla.sigla_backend.inventory.domain.repository;

import com.sigla.sigla_backend.inventory.domain.model.Equipment;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;

import java.util.List;
import java.util.Optional;

public interface EquipmentRepository {
    Equipment save(Equipment equipment);
    Optional<Equipment> findById(EquipmentId id);
    List<Equipment> findAll();
    List<Equipment> findByLaboratoryId(LaboratoryId laboratoryId);
    List<Equipment> findByWorkstationId(WorkstationId workstationId);
    void deleteById(EquipmentId id);
    boolean existsByCode(EquipmentCode code);
    boolean existsByCodeExcludingId(EquipmentCode code, EquipmentId id);
    boolean existsByWorkstationId(WorkstationId workstationId);
    boolean existsByWorkstationIdExcludingId(WorkstationId workstationId, EquipmentId id);
}
