package com.example.rickmortybff.service;

import com.example.rickmortybff.client.RickMortyClient;
import com.example.rickmortybff.dto.PersonagemResponse;
import com.example.rickmortybff.dto.PersonagensPaginadosResponse;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class PersonagemServiceTest {

    RickMortyClient client = Mockito.mock(RickMortyClient.class);
    PersonagemService service = new PersonagemService(client);

    @Test
    void deveListarPersonagens() {
        Mockito.when(client.buscarPagina(1))
                .thenReturn(new PersonagensPaginadosResponse(1, List.of(
                        new PersonagemResponse(1, "Rick")
                )));

        var response = service.listar(1);
        assertThat(response.results()).hasSize(1);
    }
}