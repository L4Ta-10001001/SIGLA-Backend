package com.sigla.sigla_backend.dashboard.application.query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryInventoryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;

public interface PublicStatusQueryRepository {

    List<PublicLaboratoryStatusResponse> getLaboratoriesStatus(LocalDate today, LocalTime now);

    List<PublicSessionTodayResponse> getSessionsToday(LocalDate today);

    PublicLaboratoryInventoryResponse getLaboratoryInventory(UUID laboratoryId);
}
