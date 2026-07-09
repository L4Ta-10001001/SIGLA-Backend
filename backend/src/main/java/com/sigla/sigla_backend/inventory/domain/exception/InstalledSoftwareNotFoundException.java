package com.sigla.sigla_backend.inventory.domain.exception;

public class InstalledSoftwareNotFoundException extends RuntimeException {

    public InstalledSoftwareNotFoundException(String id) {
        super("No se encontro el software instalado con identificador: " + id);
    }
}
