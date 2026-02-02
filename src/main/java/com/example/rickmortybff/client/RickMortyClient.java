package com.example.rickmortybff.client;

import com.example.rickmortybff.dto.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class RickMortyClient {

    private static final String BASE_URL = "https://rickandmortyapi.com/api/character";
    private final RestTemplate restTemplate = new RestTemplate();

    public PersonagensPaginadosResponse buscarPagina(int page) {
        ApiPageResponse response =
                restTemplate.getForObject(BASE_URL + "?page=" + page, ApiPageResponse.class);

        List<PersonagemResponse> personagens = response.results().stream()
                .map(c -> new PersonagemResponse(c.id(), c.name()))
                .toList();

        return new PersonagensPaginadosResponse(page, personagens);
    }

    public PersonagemResponse buscarPorNome(String nome) {
        ApiPageResponse response =
                restTemplate.getForObject(BASE_URL + "?name=" + nome, ApiPageResponse.class);

        ApiCharacter c = response.results().get(0);
        return new PersonagemResponse(c.id(), c.name());
    }
}