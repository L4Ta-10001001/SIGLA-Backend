package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.installedsoftware;

import com.sigla.sigla_backend.inventory.domain.model.InstalledSoftware;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class InstalledSoftwarePersistenceAdapter implements InstalledSoftwareRepository {

    private final InstalledSoftwareJpaRepository jpaRepository;

    public InstalledSoftwarePersistenceAdapter(InstalledSoftwareJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public InstalledSoftware save(InstalledSoftware installedSoftware) {
        return InstalledSoftwarePersistenceMapper.toDomain(
                jpaRepository.save(InstalledSoftwarePersistenceMapper.toJpaEntity(installedSoftware)));
    }

    @Override
    public Optional<InstalledSoftware> findById(InstalledSoftwareId id) {
        return jpaRepository.findById(id.value())
                .map(InstalledSoftwarePersistenceMapper::toDomain);
    }

    @Override
    public List<InstalledSoftware> findAll() {
        return jpaRepository.findAll().stream()
                .map(InstalledSoftwarePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<InstalledSoftware> findByEquipmentId(EquipmentId equipmentId) {
        return jpaRepository.findByEquipmentId(equipmentId.value()).stream()
                .map(InstalledSoftwarePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(InstalledSoftwareId id) {
        jpaRepository.deleteById(id.value());
    }
}
