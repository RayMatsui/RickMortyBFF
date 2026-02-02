package com.example.rickmortybff.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PersonagemControllerIT {

    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void endpointDeveResponder200() {
        var response = restTemplate.getForEntity("/personagens?page=1", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}