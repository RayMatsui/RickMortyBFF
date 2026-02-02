package com.example.rickmortybff.dto;

import java.util.List;

public record PaginatedCharactersResponse(
        Info info,
        List<ApiCharacterResponse> results
) {
    public record Info(int count, int pages, String next, String prev) {}
}