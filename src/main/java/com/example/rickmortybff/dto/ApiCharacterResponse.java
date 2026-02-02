package com.example.rickmortybff.dto;

public record ApiCharacterResponse(
        int id,
        String name,
        String status,
        String species
) {}