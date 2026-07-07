package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.category;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryCategory;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryCategoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryName;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LaboratoryCategoryPersistenceAdapter implements LaboratoryCategoryRepository {

    private final LaboratoryCategoryJpaRepository jpaRepository;
    private final JdbcTemplate jdbcTemplate;

    public LaboratoryCategoryPersistenceAdapter(LaboratoryCategoryJpaRepository jpaRepository,
                                                JdbcTemplate jdbcTemplate) {
        this.jpaRepository = jpaRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public LaboratoryCategory save(LaboratoryCategory category) {
        return LaboratoryCategoryPersistenceMapper.toDomain(
                jpaRepository.save(LaboratoryCategoryPersistenceMapper.toJpaEntity(category)));
    }

    @Override
    public Optional<LaboratoryCategory> findById(LaboratoryCategoryId id) {
        return jpaRepository.findById(id.value())
                .map(LaboratoryCategoryPersistenceMapper::toDomain);
    }

    @Override
    public List<LaboratoryCategory> findAll() {
        return jpaRepository.findAll().stream()
                .map(LaboratoryCategoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(LaboratoryCategoryId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByName(LaboratoryCategoryName name) {
        return jpaRepository.existsByName(name.value());
    }

    @Override
    public boolean existsByNameExcludingId(LaboratoryCategoryName name, LaboratoryCategoryId id) {
        return jpaRepository.existsByNameAndIdNot(name.value(), id.value());
    }

    @Override
    public boolean hasLaboratories(LaboratoryCategoryId id) {
        Boolean hasRecord = jdbcTemplate.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM laboratories WHERE category_id = ?)",
                Boolean.class,
                id.value()
        );

        return Boolean.TRUE.equals(hasRecord);
    }
}
