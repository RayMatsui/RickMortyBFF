package com.example.rickmortybff.client;

import com.example.rickmortybff.dto.PaginatedCharactersResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RickMortyApiClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://rickandmortyapi.com/api/character";

    public PaginatedCharactersResponse fetchCharacters(int page) {
        return restTemplate.getForObject(BASE_URL + "?page=" + page, PaginatedCharactersResponse.class);
    }
}