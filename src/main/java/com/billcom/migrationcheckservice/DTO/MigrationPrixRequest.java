package com.billcom.migrationcheckservice.DTO;

import lombok.Data;

@Data
public class MigrationPrixRequest {
    private String desInit;
    private String desTarget;
    private int rpCodeInit;
    private int rpCodeTarget;
    private String valueSource;
    private String valueTarget;
}