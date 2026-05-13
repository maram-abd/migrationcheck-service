package com.billcom.migrationcheckservice.Controllers;

import com.billcom.migrationcheckservice.DTO.*;
import com.billcom.migrationcheckservice.DTO.response.*;
import com.billcom.migrationcheckservice.Services.MigrationInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/migrationInfo")
@CrossOrigin(origins = "*")
public class MigrationInfoController {

    @Autowired
    private MigrationInfoService migrationInfoService;

    @PostMapping("/offre-source")
    public OffreSourceResponse getOffreSource(@RequestBody getOffreSourceRequest getOffreSourceRequest) {
        return migrationInfoService.getOffreSource(getOffreSourceRequest);
    }

    @PostMapping("/nbre-migration")
    public NbreMigrationResponse getNbreMigration(@RequestBody getNbreMigrationRequest getNbreMigrationRequest) {
        return migrationInfoService.getNbreMigration(getNbreMigrationRequest);
    }

    @PostMapping("/date-facture")
    public DateFactureResponse getDateFacture(@RequestBody getDateFactureRequest getDateFactureRequest) {
        return migrationInfoService.getDateFacture(getDateFactureRequest);
    }

    @PostMapping("/montant-facture")
    public MontantFactureResponse getMontantFacture(@RequestBody getMontantFactureRequest getMontantFactureRequest) {
        return migrationInfoService.getMontantFacture(getMontantFactureRequest);
    }

    @PostMapping("/eligibility")
    public EligibilityResponse getEligibility(@RequestBody getEligibilityRequest getEligibilityRequest) {
        return migrationInfoService.getEligibility(getEligibilityRequest);
    }

    @PostMapping("/migration-prix")
    public MigrationPrixResponse getMigrationPrix(@RequestBody MigrationPrixRequest request) {
        return migrationInfoService.getMigrationPrix(request);
    }

    @PostMapping("/acceleration")
    public AccelerationResponse calculateAcceleration(@RequestBody AccelerationRequest request) {
        return migrationInfoService.calculateAcceleration(request);
    }

    @PostMapping("/check-rate-plan")
    public CheckRatePlanResponse checkRatePlan(@RequestBody CheckRatePlanRequest request) {
        return migrationInfoService.checkRatePlan(request);
    }
}
