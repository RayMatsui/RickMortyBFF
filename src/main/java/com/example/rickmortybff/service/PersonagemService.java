package com.example.rickmortybff.service;

import com.example.rickmortybff.client.RickMortyClient;
import com.example.rickmortybff.dto.PersonagemResponse;
import com.example.rickmortybff.dto.PersonagensPaginadosResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class PersonagemService {

    private final RickMortyClient client;

    public PersonagemService(RickMortyClient client) {
        this.client = client;
    }

    @Cacheable("personagens-page")
    public PersonagensPaginadosResponse listar(int page) {
        return client.buscarPagina(page);
    }

    @Cacheable("personagem-nome")
    public PersonagemResponse buscarPorNome(String nome) {
        return client.buscarPorNome(nome);
    }
}