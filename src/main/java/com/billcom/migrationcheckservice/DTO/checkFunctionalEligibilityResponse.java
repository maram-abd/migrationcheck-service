package com.billcom.migrationcheckservice.DTO;

import lombok.Data;

@Data
public class checkFunctionalEligibilityResponse {
    private boolean eligible;
    private ResponseDetails response;
}
