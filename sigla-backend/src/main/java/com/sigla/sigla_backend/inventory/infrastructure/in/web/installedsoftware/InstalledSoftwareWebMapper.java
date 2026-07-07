package com.sigla.sigla_backend.inventory.infrastructure.in.web.installedsoftware;

import com.sigla.sigla_backend.inventory.application.installedsoftware.command.CreateInstalledSoftwareCommand;
import com.sigla.sigla_backend.inventory.application.installedsoftware.command.UpdateInstalledSoftwareCommand;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class InstalledSoftwareWebMapper {

    public CreateInstalledSoftwareCommand toCommand(CreateInstalledSoftwareRequest request) {
        return new CreateInstalledSoftwareCommand(request.equipmentId(), request.name(), request.version());
    }

    public UpdateInstalledSoftwareCommand toCommand(UUID id, UpdateInstalledSoftwareRequest request) {
        return new UpdateInstalledSoftwareCommand(id, request.equipmentId(), request.name(), request.version());
    }
}
