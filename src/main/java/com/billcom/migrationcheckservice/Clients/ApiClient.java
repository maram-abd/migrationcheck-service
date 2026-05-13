package com.billcom.migrationcheckservice.Clients;

import com.billcom.migrationcheckservice.DTO.*;
import com.billcom.migrationcheckservice.DTO.response.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class ApiClient {

    private static final Logger log = LoggerFactory.getLogger(ApiClient.class);

    @Autowired
    private RestTemplate restTemplate;

    @Value("${external.api.base-url}")
    private String baseUrl;

    @Value("${external.api.endpoints.checkEligibility}")
    private String checkEligibilityPath;

    @Value("${external.api.endpoints.calculateAcceleration}")
    private String accelerationPath;

    @Value("${external.api.endpoints.getOffreSource}")
    private String offreSourcePath;

    @Value("${external.api.endpoints.getNbreMigration}")
    private String nbreMigrationPath;

    @Value("${external.api.endpoints.getDateFacture}")
    private String dateFacturePath;

    @Value("${external.api.endpoints.getMontantFacture}")
    private String montantFacturePath;

    @Value("${external.api.endpoints.getEligibility}")
    private String eligibilityPath;

    @Value("${external.api.endpoints.getMigrationPrix}")
    private String migrationPrixPath;

    @Value("${external.api.endpoints.checkRatePlan}")
    private String checkRatePlanPath;

    @Value("${pdc.api.user}")
    private String username;

    @Value("${pdc.api.password}")
    private String password;

    private String buildUrl(String path) {
        return baseUrl + path;
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        String auth = username + ":" + password;
        byte[] encodedAuth = Base64.getEncoder()
                .encode(auth.getBytes(StandardCharsets.US_ASCII));

        headers.set("Authorization", "Basic " + new String(encodedAuth));
        return headers;
    }

    // ===================== CHECK ELIGIBILITY =====================
    public checkFunctionalEligibilityResponse checkFunctionalEligibility(MigrationEligibilityRequest request) {

        log.info("➡CALL API [checkFunctionalEligibility] URL={}", buildUrl(checkEligibilityPath));
        log.info(" REQUEST [checkFunctionalEligibility] = {}", request);

        try {
            HttpEntity<MigrationEligibilityRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<checkFunctionalEligibilityResponse> response =
                    restTemplate.exchange(
                            buildUrl(checkEligibilityPath),
                            HttpMethod.POST,
                            entity,
                            checkFunctionalEligibilityResponse.class
                    );

            log.info("📥 RESPONSE STATUS [checkFunctionalEligibility] = {}", response.getStatusCode());
            log.info("📥 RESPONSE BODY [checkFunctionalEligibility] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [checkFunctionalEligibility] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== OFFRE SOURCE =====================
    public OffreSourceResponse getOffreSource(getOffreSourceRequest request) {

        log.info("➡CALL API [getOffreSource] URL={}", buildUrl(offreSourcePath));
        log.info(" REQUEST [getOffreSource] = {}", request);

        try {
            HttpEntity<getOffreSourceRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<OffreSourceResponse> response =
                    restTemplate.exchange(
                            buildUrl(offreSourcePath),
                            HttpMethod.POST,
                            entity,
                            OffreSourceResponse.class
                    );

            log.info(" RESPONSE STATUS [getOffreSource] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [getOffreSource] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error("❌ ERROR [getOffreSource] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== NBRE MIGRATION =====================
    public NbreMigrationResponse getNbreMigration(getNbreMigrationRequest request) {

        log.info("➡ CALL API [getNbreMigration] URL={}", buildUrl(nbreMigrationPath));
        log.info(" REQUEST [getNbreMigration] = {}", request);

        try {
            HttpEntity<getNbreMigrationRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<NbreMigrationResponse> response =
                    restTemplate.exchange(
                            buildUrl(nbreMigrationPath),
                            HttpMethod.POST,
                            entity,
                            NbreMigrationResponse.class
                    );

            log.info("📥 RESPONSE STATUS [getNbreMigration] = {}", response.getStatusCode());
            log.info("📥 RESPONSE BODY [getNbreMigration] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error("❌ ERROR [getNbreMigration] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== DATE FACTURE =====================
    public DateFactureResponse getDateFacture(getDateFactureRequest request) {

        log.info("➡ CALL API [getDateFacture] URL={}", buildUrl(dateFacturePath));
        log.info(" REQUEST [getDateFacture] = {}", request);

        try {
            HttpEntity<getDateFactureRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<DateFactureResponse> response =
                    restTemplate.exchange(
                            buildUrl(dateFacturePath),
                            HttpMethod.POST,
                            entity,
                            DateFactureResponse.class
                    );

            log.info("📥 RESPONSE STATUS [getDateFacture] = {}", response.getStatusCode());
            log.info("📥 RESPONSE BODY [getDateFacture] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [getDateFacture] csId={} | {}", request.getCsId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== MONTANT FACTURE =====================
    public MontantFactureResponse getMontantFacture(getMontantFactureRequest request) {

        log.info("➡ CALL API [getMontantFacture] URL={}", buildUrl(montantFacturePath));
        log.info(" REQUEST [getMontantFacture] = {}", request);

        try {
            HttpEntity<getMontantFactureRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<MontantFactureResponse> response =
                    restTemplate.exchange(
                            buildUrl(montantFacturePath),
                            HttpMethod.POST,
                            entity,
                            MontantFactureResponse.class
                    );

            log.info(" RESPONSE STATUS [getMontantFacture] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [getMontantFacture] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [getMontantFacture] csId={} | {}", request.getCsId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== ELIGIBILITY =====================
    public EligibilityResponse getEligibility(getEligibilityRequest request) {

        log.info("➡CALL API [getEligibility] URL={}", buildUrl(eligibilityPath));
        log.info(" REQUEST [getEligibility] = {}", request);

        try {
            HttpEntity<getEligibilityRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<EligibilityResponse> response =
                    restTemplate.exchange(
                            buildUrl(eligibilityPath),
                            HttpMethod.POST,
                            entity,
                            EligibilityResponse.class
                    );

            log.info(" RESPONSE STATUS [getEligibility] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [getEligibility] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [getEligibility] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== MIGRATION PRIX =====================
    public MigrationPrixResponse getMigrationPrix(MigrationPrixRequest request) {

        log.info("➡ CALL API [getMigrationPrix] URL={}", buildUrl(migrationPrixPath));
        log.info(" REQUEST [getMigrationPrix] = {}", request);

        try {
            HttpEntity<MigrationPrixRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<MigrationPrixResponse> response =
                    restTemplate.exchange(
                            buildUrl(migrationPrixPath),
                            HttpMethod.POST,
                            entity,
                            MigrationPrixResponse.class
                    );

            log.info(" RESPONSE STATUS [getMigrationPrix] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [getMigrationPrix] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [getMigrationPrix] | {}", e.getMessage(), e);
            return null;
        }
    }

    // ===================== ACCELERATION =====================
    public AccelerationResponse calculateAcceleration(AccelerationRequest request) {

        log.info("➡ CALL API [calculateAcceleration] URL={}", buildUrl(accelerationPath));
        log.info(" REQUEST [calculateAcceleration] = {}", request);

        try {
            HttpEntity<AccelerationRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<AccelerationResponse> response =
                    restTemplate.exchange(
                            buildUrl(accelerationPath),
                            HttpMethod.POST,
                            entity,
                            AccelerationResponse.class
                    );

            log.info(" RESPONSE STATUS [calculateAcceleration] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [calculateAcceleration] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [calculateAcceleration] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }

    // ===================== RATE PLAN =====================
    public CheckRatePlanResponse checkRatePlan(CheckRatePlanRequest request) {

        log.info("➡ CALL API [checkRatePlan] URL={}", buildUrl(checkRatePlanPath));
        log.info(" REQUEST [checkRatePlan] = {}", request);

        try {
            HttpEntity<CheckRatePlanRequest> entity =
                    new HttpEntity<>(request, createHeaders());

            ResponseEntity<CheckRatePlanResponse> response =
                    restTemplate.exchange(
                            buildUrl(checkRatePlanPath),
                            HttpMethod.POST,
                            entity,
                            CheckRatePlanResponse.class
                    );

            log.info(" RESPONSE STATUS [checkRatePlan] = {}", response.getStatusCode());
            log.info(" RESPONSE BODY [checkRatePlan] = {}", response.getBody());

            return response.getBody();

        } catch (RestClientException e) {
            log.error(" ERROR [checkRatePlan] coId={} | {}", request.getCoId(), e.getMessage(), e);
            return null;
        }
    }
}