package com.sigla.sigla_backend.dashboard.application.query;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryInventoryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;
import com.sigla.sigla_backend.shared.application.dto.PagedResponse;

public interface PublicStatusQueryRepository {

    PagedResponse<PublicLaboratoryStatusResponse> getLaboratoriesStatus(
            LocalDate today, LocalTime now, int page, int size, UUID facultyId, String search);

    List<PublicSessionTodayResponse> getSessions(
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            UUID laboratoryId,
            UUID facultyId,
            UUID academicProgramId,
            String search);

    PublicLaboratoryInventoryResponse getLaboratoryInventory(UUID laboratoryId);
}
