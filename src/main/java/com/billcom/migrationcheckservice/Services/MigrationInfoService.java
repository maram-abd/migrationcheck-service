package com.billcom.migrationcheckservice.Services;

import com.billcom.migrationcheckservice.DTO.*;
import com.billcom.migrationcheckservice.DTO.response.*;

public interface MigrationInfoService {

    OffreSourceResponse getOffreSource(getOffreSourceRequest request);

    NbreMigrationResponse getNbreMigration(getNbreMigrationRequest getNbreMigrationRequest);

    DateFactureResponse getDateFacture(getDateFactureRequest getDateFactureRequest);

    MontantFactureResponse getMontantFacture(getMontantFactureRequest getMontantFactureRequest);

    EligibilityResponse getEligibility(getEligibilityRequest getEligibilityRequest);

    MigrationPrixResponse getMigrationPrix( MigrationPrixRequest MigrationPrixRequest);

    AccelerationResponse calculateAcceleration(AccelerationRequest request);

    CheckRatePlanResponse checkRatePlan(CheckRatePlanRequest request);
}