package com.billcom.migrationcheckservice.DTO.response;

import lombok.Data;

@Data
public class MontantFactureResponse extends BaseResponse{


    private Montant montant;
    @Data
    public static class Montant {
        private double amount;
        private String currency;
    }


}