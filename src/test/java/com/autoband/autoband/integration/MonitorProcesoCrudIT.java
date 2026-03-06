package com.autoband.autoband.integration;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonitorProcesoCrudIT extends BaseIntegrationTest {
    private static final Pattern ID_PATTERN = Pattern.compile("\\\"id\\\"\\s*:\\s*(\\d+)");

    @Test
    void fullCrudFlowOverHttp() throws Exception {
    String uniqueName = "monitor-it-" + System.nanoTime();
    ResponseEntity<String> createResp = restTemplate.exchange(
        "/api/v1/monitores-proceso",
        HttpMethod.POST,
        authJsonEntity(Map.of(
            "nombre", uniqueName,
            "canal", "1",
            "activo", true
        )),
        String.class
    );
    assertEquals(HttpStatus.CREATED, createResp.getStatusCode());

    long id = extractId(createResp.getBody());

    ResponseEntity<String> getResp = restTemplate.exchange(
        "/api/v1/monitores-proceso/" + id,
        HttpMethod.GET,
        authEmptyEntity(),
        String.class
    );
    assertEquals(HttpStatus.OK, getResp.getStatusCode());

    ResponseEntity<String> listResp = restTemplate.exchange(
        "/api/v1/monitores-proceso?page=0&size=10",
        HttpMethod.GET,
        authEmptyEntity(),
        String.class
    );
    assertEquals(HttpStatus.OK, listResp.getStatusCode());
    assertTrue(listResp.getBody().contains("\"items\""));

    ResponseEntity<Void> deleteResp = restTemplate.exchange(
        "/api/v1/monitores-proceso/" + id,
        HttpMethod.DELETE,
        authEmptyEntity(),
        Void.class
    );
    assertEquals(HttpStatus.NO_CONTENT, deleteResp.getStatusCode());

    ResponseEntity<String> getAfterDeleteResp = restTemplate.exchange(
        "/api/v1/monitores-proceso/" + id,
        HttpMethod.GET,
        authEmptyEntity(),
        String.class
    );
    assertEquals(HttpStatus.NOT_FOUND, getAfterDeleteResp.getStatusCode());
    }

    private long extractId(String body) {
        Matcher matcher = ID_PATTERN.matcher(body);
        assertTrue(matcher.find());
        return Long.parseLong(matcher.group(1));
    }
}
