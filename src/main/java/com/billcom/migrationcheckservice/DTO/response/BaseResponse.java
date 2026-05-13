package com.billcom.migrationcheckservice.DTO.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BaseResponse {
    @JsonProperty("bscsErrorCode")
    private String bscsErrorCode;

    @JsonProperty("comment")
    private String comment;

    @JsonProperty("isSuccessful")
    private boolean isSuccessful;
}