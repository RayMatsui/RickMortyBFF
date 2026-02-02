package com.example.rickmortybff.controller;

import com.example.rickmortybff.dto.PersonagemResponse;
import com.example.rickmortybff.dto.PersonagensPaginadosResponse;
import com.example.rickmortybff.service.PersonagemService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService service;

    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @GetMapping
    public PersonagensPaginadosResponse listar(@RequestParam int page) {
        return service.listar(page);
    }

    @GetMapping("/{nome}")
    public PersonagemResponse buscarPorNome(@PathVariable String nome) {
        return service.buscarPorNome(nome);
    }
}