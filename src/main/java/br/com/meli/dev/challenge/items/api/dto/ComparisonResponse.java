package br.com.meli.dev.challenge.items.api.dto;

import br.com.meli.dev.challenge.items.domain.Item;
import java.util.List;
import java.util.Map;

// DTO usado para retornar resultado da comparação de itens
public record ComparisonResponse(
        // lista dos itens consultados
        List<Item> items,
        // matriz de comparação: chave = especificação (ex: RAM), valor = map<idItem, valor>
        Map<String, Map<String,String>> comparison
) {}
