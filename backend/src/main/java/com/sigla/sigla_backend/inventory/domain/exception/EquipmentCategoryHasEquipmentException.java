package com.sigla.sigla_backend.inventory.domain.exception;

public class EquipmentCategoryHasEquipmentException extends RuntimeException {

    public EquipmentCategoryHasEquipmentException(String id) {
        super("No se puede eliminar la categoria porque tiene equipos asociados: " + id);
    }
}
