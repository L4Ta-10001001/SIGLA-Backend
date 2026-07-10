package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.building;

import com.sigla.sigla_backend.laboratory.domain.model.Building;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingName;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BuildingPersistenceAdapter implements BuildingRepository {

    private final BuildingJpaRepository jpaRepository;
    private final JdbcTemplate jdbcTemplate;

    public BuildingPersistenceAdapter(BuildingJpaRepository jpaRepository, JdbcTemplate jdbcTemplate) {
        this.jpaRepository = jpaRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Building save(Building building) {
        return BuildingPersistenceMapper.toDomain(
                jpaRepository.save(BuildingPersistenceMapper.toJpaEntity(building)));
    }

    @Override
    public Optional<Building> findById(BuildingId id) {
        return jpaRepository.findById(id.value())
                .map(BuildingPersistenceMapper::toDomain);
    }

    @Override
    public List<Building> findAll() {
        return jpaRepository.findAll().stream()
                .map(BuildingPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(BuildingId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByName(BuildingName name) {
        return jpaRepository.existsByName(name.value());
    }

    @Override
    public boolean existsByNameExcludingId(BuildingName name, BuildingId id) {
        return jpaRepository.existsByNameAndIdNot(name.value(), id.value());
    }

    @Override
    public boolean hasLaboratories(BuildingId id) {
        Boolean hasRecord = jdbcTemplate.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM laboratories WHERE building_id = ?)",
                Boolean.class,
                id.value()
        );

        return Boolean.TRUE.equals(hasRecord);
    }
}
