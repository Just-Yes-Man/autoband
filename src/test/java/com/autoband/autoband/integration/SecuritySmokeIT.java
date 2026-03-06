package com.autoband.autoband.integration;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SecuritySmokeIT extends BaseIntegrationTest {

    @Test
    void shouldReturn401WithoutCredentials() {
        ResponseEntity<String> unauthorized = restTemplate.getForEntity(
                "/api/v1/clientes?page=0&size=1",
                String.class
        );
        assertEquals(HttpStatus.UNAUTHORIZED, unauthorized.getStatusCode());
    }

    @Test
    void shouldAllowRequestWithCredentials() {
        ResponseEntity<String> authorized = restTemplate.exchange(
                "/api/v1/clientes?page=0&size=1",
                HttpMethod.GET,
                authEmptyEntity(),
                String.class
        );
        assertEquals(HttpStatus.OK, authorized.getStatusCode());
    }
}
