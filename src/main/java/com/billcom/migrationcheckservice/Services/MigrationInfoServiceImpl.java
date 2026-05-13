package com.billcom.migrationcheckservice.Services;

import com.billcom.migrationcheckservice.Clients.ApiClient;
import com.billcom.migrationcheckservice.DTO.*;
import com.billcom.migrationcheckservice.DTO.response.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MigrationInfoServiceImpl implements MigrationInfoService {
    private static final Logger log = LoggerFactory.getLogger(MigrationInfoServiceImpl.class);

    @Autowired
    private ApiClient apiClient;

    @Override
    public OffreSourceResponse getOffreSource(getOffreSourceRequest getOffreSourceRequest) {
        return apiClient.getOffreSource(getOffreSourceRequest);
    }

    @Override
    public NbreMigrationResponse getNbreMigration(getNbreMigrationRequest request) {
        return apiClient.getNbreMigration(request);
    }

    @Override
    public DateFactureResponse getDateFacture(getDateFactureRequest request) {
        return apiClient.getDateFacture(request);
    }

    @Override
    public MontantFactureResponse getMontantFacture(getMontantFactureRequest request) {
        return apiClient.getMontantFacture(request);
    }

    @Override
    public EligibilityResponse getEligibility(getEligibilityRequest request) {
        return apiClient.getEligibility(request);
    }

    @Override
    public MigrationPrixResponse getMigrationPrix(MigrationPrixRequest request) {
        return apiClient.getMigrationPrix(request);
    }

    @Override
    public AccelerationResponse calculateAcceleration(AccelerationRequest request) {
        return apiClient.calculateAcceleration(request);
    }

    @Override
    public CheckRatePlanResponse checkRatePlan(CheckRatePlanRequest request) {
        return apiClient.checkRatePlan(request);
    }
}