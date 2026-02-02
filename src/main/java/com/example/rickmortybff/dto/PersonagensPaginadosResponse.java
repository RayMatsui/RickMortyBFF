package com.example.rickmortybff.dto;

import java.util.List;

public record PersonagensPaginadosResponse(int page, List<PersonagemResponse> results) {
}