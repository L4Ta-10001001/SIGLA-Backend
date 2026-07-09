package com.sigla.sigla_backend.dashboard.application.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.application.incident.usecase.ListIncidentsByLaboratoryUseCase;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;

@Service
public class ListPublicActiveIncidentsByLaboratoryUseCase {

    private final ListIncidentsByLaboratoryUseCase listIncidentsByLaboratoryUseCase;

    public ListPublicActiveIncidentsByLaboratoryUseCase(ListIncidentsByLaboratoryUseCase listIncidentsByLaboratoryUseCase) {
        this.listIncidentsByLaboratoryUseCase = listIncidentsByLaboratoryUseCase;
    }

    @Transactional(readOnly = true)
    public List<IncidentResponse> execute(UUID laboratoryId) {
        return listIncidentsByLaboratoryUseCase.execute(laboratoryId).stream()
                .filter(incident -> incident.status() == IncidentStatus.OPEN || incident.status() == IncidentStatus.IN_PROGRESS)
                .toList();
    }
}
