package br.com.meli.dev.challenge.items.api.dto;

import br.com.meli.dev.challenge.items.domain.Item;
import java.util.List;

// DTO usado para retornar uma lista de itens encontrados
public record ItemResponse(
        // lista de itens retornados pela API
        List<Item> items
) {}
