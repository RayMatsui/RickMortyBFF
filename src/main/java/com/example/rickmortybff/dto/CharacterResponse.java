package com.example.rickmortybff.dto;

public record CharacterResponse(
        int id,
        String name,
        String status,
        String species
) {}