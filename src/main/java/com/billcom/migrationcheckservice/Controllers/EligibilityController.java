package com.billcom.migrationcheckservice.Controllers;

import com.billcom.migrationcheckservice.DTO.MigrationEligibilityRequest;
import com.billcom.migrationcheckservice.DTO.MigrationEligibilityResponse;
import com.billcom.migrationcheckservice.Services.MigrationEligibilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/migration")
@CrossOrigin(origins = "*")
public class EligibilityController {

    @Autowired
    private MigrationEligibilityService migrationEligibilityService;

    /**
     * vérifier éligibilité migration
     */
    @PostMapping("/check-eligibility")
    public MigrationEligibilityResponse checkEligibility(
            @RequestBody MigrationEligibilityRequest request) {

        return migrationEligibilityService.checkEligibility(request.getCoId());
    }
}