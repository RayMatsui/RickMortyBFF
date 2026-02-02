package com.example.rickmortybff.service;

import com.example.rickmortybff.client.RickMortyApiClient;
import com.example.rickmortybff.dto.PaginatedCharactersResponse;
import org.springframework.stereotype.Service;

@Service
public class CharacterService {

    private final RickMortyApiClient client;

    public CharacterService(RickMortyApiClient client) {
        this.client = client;
    }

    public PaginatedCharactersResponse getCharacters(int page) {
        return client.fetchCharacters(page);
    }
}