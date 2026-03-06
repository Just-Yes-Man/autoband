package com.autoband.autoband.integration;

import org.junit.jupiter.api.TestInstance;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;

import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseIntegrationTest {

	@Autowired
	protected TestRestTemplate restTemplate;

	protected HttpHeaders authHeaders() {
		HttpHeaders headers = new HttpHeaders();
		headers.setBasicAuth("tester", "testpass");
		headers.setContentType(MediaType.APPLICATION_JSON);
		return headers;
	}

	protected HttpEntity<Map<String, Object>> authJsonEntity(Map<String, Object> body) {
		return new HttpEntity<>(body, authHeaders());
	}

	protected HttpEntity<Void> authEmptyEntity() {
		return new HttpEntity<>(authHeaders());
	}
}
