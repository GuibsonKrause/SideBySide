package br.com.meli.dev.challenge.items.usecase;

import br.com.meli.dev.challenge.items.api.dto.ComparisonResponse;
import br.com.meli.dev.challenge.items.api.dto.ItemResponse;
import br.com.meli.dev.challenge.items.repo.ItemRepository;
import br.com.meli.dev.challenge.items.shared.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service // camada de negócio (use cases)
public class ItemService {
    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public ItemResponse getItemsByIds(List<String> ids) {
        // busca itens no repositório
        var items = repo.findAllByIds(ids);
        // regra: se não encontrar nenhum, lança 404
        if (items.isEmpty()) throw new NotFoundException("Items not found");
        // encapsula resultado no DTO de resposta
        return new ItemResponse(items);
    }

    public ComparisonResponse compare(List<String> ids) {
        // busca itens no repositório
        var items = repo.findAllByIds(ids);
        // regra: precisa de pelo menos 2 para comparar
        if (items.size() < 2) throw new NotFoundException("At least two items required");

        // junta todas as chaves de especificações dos itens (ex: RAM, Display)
        var keys = new LinkedHashSet<String>();
        for (var it : items) keys.addAll(it.specifications().keySet());

        // monta matriz: cada chave -> (idItem -> valor da especificação)
        Map<String, Map<String,String>> matrix = new LinkedHashMap<>();
        for (var key : keys) {
            Map<String,String> row = new LinkedHashMap<>();
            for (var it : items) row.put(it.id(), it.specifications().getOrDefault(key, ""));
            matrix.put(key, row);
        }

        // retorna itens + comparação
        return new ComparisonResponse(items, matrix);
    }
}
