package com.billcom.migrationcheckservice.DTO;

import lombok.Data;

@Data
public class CheckRatePlanRequest {
    private int rpcode;
    private String des;
    private String value;
    private Long coId;
}