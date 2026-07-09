package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment;

import com.sigla.sigla_backend.inventory.domain.model.Equipment;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EquipmentPersistenceAdapter implements EquipmentRepository {

    private final EquipmentJpaRepository jpaRepository;

    public EquipmentPersistenceAdapter(EquipmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Equipment save(Equipment equipment) {
        return EquipmentPersistenceMapper.toDomain(
                jpaRepository.save(EquipmentPersistenceMapper.toJpaEntity(equipment)));
    }

    @Override
    public Optional<Equipment> findById(EquipmentId id) {
        return jpaRepository.findById(id.value())
                .map(EquipmentPersistenceMapper::toDomain);
    }

    @Override
    public List<Equipment> findAll() {
        return jpaRepository.findAll().stream()
                .map(EquipmentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Equipment> findByLaboratoryId(LaboratoryId laboratoryId) {
        return jpaRepository.findByLaboratoryId(laboratoryId.value()).stream()
                .map(EquipmentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Equipment> findByWorkstationId(WorkstationId workstationId) {
        return jpaRepository.findByWorkstationId(workstationId.value()).stream()
                .map(EquipmentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(EquipmentId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByCode(EquipmentCode code) {
        return jpaRepository.existsByCode(code.value());
    }

    @Override
    public boolean existsByCodeExcludingId(EquipmentCode code, EquipmentId id) {
        return jpaRepository.existsByCodeAndIdNot(code.value(), id.value());
    }

    @Override
    public boolean existsByWorkstationId(WorkstationId workstationId) {
        return jpaRepository.existsByWorkstationId(workstationId.value());
    }

    @Override
    public boolean existsByWorkstationIdExcludingId(WorkstationId workstationId, EquipmentId id) {
        return jpaRepository.existsByWorkstationIdAndIdNot(workstationId.value(), id.value());
    }
}
