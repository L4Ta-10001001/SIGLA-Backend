package com.sigla.sigla_backend.dashboard.application.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryInventoryResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;

@Service
public class GetPublicLaboratoryInventoryUseCase {

    private final PublicStatusQueryRepository publicStatusQueryRepository;

    public GetPublicLaboratoryInventoryUseCase(PublicStatusQueryRepository publicStatusQueryRepository) {
        this.publicStatusQueryRepository = publicStatusQueryRepository;
    }

    @Transactional(readOnly = true)
    public PublicLaboratoryInventoryResponse execute(UUID laboratoryId) {
        return publicStatusQueryRepository.getLaboratoryInventory(laboratoryId);
    }
}
