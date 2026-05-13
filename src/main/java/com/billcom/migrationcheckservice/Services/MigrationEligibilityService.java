package com.billcom.migrationcheckservice.Services;




import com.billcom.migrationcheckservice.Clients.ApiClient;
import com.billcom.migrationcheckservice.DTO.checkFunctionalEligibilityResponse;
import com.billcom.migrationcheckservice.DTO.MigrationEligibilityRequest;
import com.billcom.migrationcheckservice.DTO.MigrationEligibilityResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MigrationEligibilityService {
    private static final Logger log = LoggerFactory.getLogger(MigrationEligibilityService.class);


    @Autowired
    private ApiClient apiClient;

    /**
     * Vérifie l'éligibilité de migration d'un contrat
     */
    public MigrationEligibilityResponse checkEligibility(Long coId) {


        if (coId == null || coId <= 0) {
            return new MigrationEligibilityResponse(
                    false,
                    "coId invalide"
            );
        }


        MigrationEligibilityRequest request = new MigrationEligibilityRequest();
        request.setCoId(coId);


        checkFunctionalEligibilityResponse EligibilityResponse =
                apiClient.checkFunctionalEligibility(request);


        checkFunctionalEligibilityResponse eligibilityResponse =
                apiClient.checkFunctionalEligibility(request);

        if (eligibilityResponse == null || eligibilityResponse.getResponse() == null) {
            return new MigrationEligibilityResponse(
                    false,
                    "Erreur lors de l'appel du service d'éligibilité"
            );
        }

        boolean success = eligibilityResponse.isEligible();
        log.info("iseligible"+success);
        String message = eligibilityResponse.getResponse().getComment();
        log.info("message "+message);
        return new MigrationEligibilityResponse(success, message);
    }
}