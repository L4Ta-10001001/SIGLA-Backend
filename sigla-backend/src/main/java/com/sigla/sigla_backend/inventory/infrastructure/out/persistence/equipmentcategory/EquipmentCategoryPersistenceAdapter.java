package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategory;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryName;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EquipmentCategoryPersistenceAdapter implements EquipmentCategoryRepository {

    private final EquipmentCategoryJpaRepository jpaRepository;
    private final JdbcTemplate jdbcTemplate;

    public EquipmentCategoryPersistenceAdapter(EquipmentCategoryJpaRepository jpaRepository, JdbcTemplate jdbcTemplate) {
        this.jpaRepository = jpaRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public EquipmentCategory save(EquipmentCategory category) {
        return EquipmentCategoryPersistenceMapper.toDomain(
                jpaRepository.save(EquipmentCategoryPersistenceMapper.toJpaEntity(category)));
    }

    @Override
    public Optional<EquipmentCategory> findById(EquipmentCategoryId id) {
        return jpaRepository.findById(id.value())
                .map(EquipmentCategoryPersistenceMapper::toDomain);
    }

    @Override
    public List<EquipmentCategory> findAll() {
        return jpaRepository.findAll().stream()
                .map(EquipmentCategoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(EquipmentCategoryId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByName(EquipmentCategoryName name) {
        return jpaRepository.existsByName(name.value());
    }

    @Override
    public boolean existsByNameExcludingId(EquipmentCategoryName name, EquipmentCategoryId id) {
        return jpaRepository.existsByNameAndIdNot(name.value(), id.value());
    }

    @Override
    public boolean hasEquipment(EquipmentCategoryId id) {
        if (!tableExists("equipment")) {
            return false;
        }

        Boolean hasRecord = jdbcTemplate.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM equipment WHERE category_id = ?)",
                Boolean.class,
                id.value()
        );

        return Boolean.TRUE.equals(hasRecord);
    }

    private boolean tableExists(String tableName) {
        Boolean exists = jdbcTemplate.queryForObject(
                """
                SELECT EXISTS (
                    SELECT 1
                    FROM information_schema.tables
                    WHERE table_schema = 'public'
                      AND table_name = ?
                )
                """,
                Boolean.class,
                tableName
        );

        return Boolean.TRUE.equals(exists);
    }
}
