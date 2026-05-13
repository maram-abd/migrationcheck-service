package com.billcom.migrationcheckservice.DTO;

import lombok.Data;

@Data
public class ResponseDetails {
    private String comment;
    private String error;
    private boolean isSuccessful;
}
