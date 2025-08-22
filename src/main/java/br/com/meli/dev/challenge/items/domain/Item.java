package br.com.meli.dev.challenge.items.domain;

import java.math.BigDecimal;
import java.util.Map;

// Entidade de domínio que representa um item comparável
public record Item(
        // identificador único do item
        String id,
        // nome do produto
        String name,
        // URL da imagem do produto
        String imageUrl,
        // breve descrição
        String description,
        // preço monetário
        BigDecimal price,
        // avaliação média (ex: 4.6 de 5)
        double rating,
        // especificações técnicas chave-valor (ex: RAM=8GB, Display=6.5 AMOLED)
        Map<String,String> specifications
) {}
