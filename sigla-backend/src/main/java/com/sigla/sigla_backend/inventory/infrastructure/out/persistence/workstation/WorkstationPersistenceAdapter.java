package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation;

import com.sigla.sigla_backend.inventory.domain.model.Workstation;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WorkstationPersistenceAdapter implements WorkstationRepository {

    private final WorkstationJpaRepository jpaRepository;

    public WorkstationPersistenceAdapter(WorkstationJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Workstation save(Workstation workstation) {
        return WorkstationPersistenceMapper.toDomain(
                jpaRepository.save(WorkstationPersistenceMapper.toJpaEntity(workstation)));
    }

    @Override
    public Optional<Workstation> findById(WorkstationId id) {
        return jpaRepository.findById(id.value())
                .map(WorkstationPersistenceMapper::toDomain);
    }

    @Override
    public List<Workstation> findAll() {
        return jpaRepository.findAll().stream()
                .map(WorkstationPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Workstation> findByLaboratoryId(LaboratoryId laboratoryId) {
        return jpaRepository.findByLaboratoryId(laboratoryId.value()).stream()
                .map(WorkstationPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(WorkstationId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByCode(WorkstationCode code) {
        return jpaRepository.existsByCode(code.value());
    }

    @Override
    public boolean existsByCodeExcludingId(WorkstationCode code, WorkstationId id) {
        return jpaRepository.existsByCodeAndIdNot(code.value(), id.value());
    }

    @Override
    public boolean existsByLaboratoryPosition(LaboratoryId laboratoryId, int rowNumber, int columnNumber) {
        return jpaRepository.existsByLaboratoryIdAndRowNumberAndColumnNumber(
                laboratoryId.value(), rowNumber, columnNumber);
    }

    @Override
    public boolean existsByLaboratoryPositionExcludingId(LaboratoryId laboratoryId, int rowNumber, int columnNumber,
                                                         WorkstationId id) {
        return jpaRepository.existsByLaboratoryIdAndRowNumberAndColumnNumberAndIdNot(
                laboratoryId.value(), rowNumber, columnNumber, id.value());
    }
}
