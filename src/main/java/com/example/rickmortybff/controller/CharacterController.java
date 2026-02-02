package com.example.rickmortybff.controller;

import com.example.rickmortybff.dto.PaginatedCharactersResponse;
import com.example.rickmortybff.service.CharacterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CharacterController {

    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping("/characters")
    public PaginatedCharactersResponse getCharacters(@RequestParam(defaultValue = "1") int page) {
        return service.getCharacters(page);
    }
}