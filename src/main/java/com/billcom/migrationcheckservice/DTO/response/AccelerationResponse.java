package com.billcom.migrationcheckservice.DTO.response;

import lombok.Data;

@Data
public class AccelerationResponse extends BaseResponse{


    private Double actualForfait;
    private String dateFin;
    private Double montant;
    private Integer nbMois;
    private String remise;
    private Double targetForfait;

}