package com.billcom.migrationcheckservice.DTO;

import lombok.Data;

@Data
public class AccelerationRequest {
    private Long coId;
    private String date;
    private String desTarget;
    private int rpCodeTarget;
    private String valueTarget;
}