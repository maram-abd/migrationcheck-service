package com.billcom.migrationcheckservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MigrationEligibilityResponse {
    private boolean isSuccessful;
    private String message;


}