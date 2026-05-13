package com.billcom.migrationcheckservice.DTO.response;

import lombok.Data;

import java.util.List;
@Data
public class EligibilityResponse  extends BaseResponse{


    private List<Offer> offer;
    @Data
    public static class Offer {
        private String des;
        private int rpcode;
        private String type;
        private String value;
        private String shdes;
    }

}