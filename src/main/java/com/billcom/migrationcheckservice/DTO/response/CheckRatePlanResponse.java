package com.billcom.migrationcheckservice.DTO.response;

import lombok.Data;

import java.util.List;
@Data
public class CheckRatePlanResponse extends BaseResponse {

    private List<CommunService> communServices;
    private List<IncompatibleService> incompatibleServices;
    private List<MissingService> missingServices;

    @Data
    public static class CommunService {
        private String description;
        private List<Param> param;
        private int sncode;
        private Integer  spcode;
        private String shdes;
        private String spcodeShdes;
    }

    @Data
    public static class IncompatibleService {
        private String description;
        private int sncode;
        private Integer  spcode;
        private String shdes;
        private String spcodeShdes;
    }

    @Data
    public static class MissingService {
        private String description;
        private List<Param> param;
        private int sncode;
        private Integer  spcode;
        private String shdes;
        private String spcodeShdes;
    }

    @Data
    public static class Param {
        private String prmDes;
        private int prmId;
        private String prmType;
        private String value;
        private String valueDes;
        private String prmShdes;
    }
}