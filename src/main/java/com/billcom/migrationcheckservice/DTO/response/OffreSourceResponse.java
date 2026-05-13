package com.billcom.migrationcheckservice.DTO.response;

import lombok.Data;

@Data
public class OffreSourceResponse extends BaseResponse{


    private OfferSource offerSource;
    @Data
    public static class OfferSource {
        private String des;
        private int rpcode;
        private String type;
        private String value;
    }


}