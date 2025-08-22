package br.com.meli.dev.challenge.items.repo;

import br.com.meli.dev.challenge.items.domain.Item;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Repository // componente de acesso a dados (file-based)
public class ItemRepository {
    // cache imutável em memória: id -> Item
    private final Map<String, Item> items;

    public ItemRepository(ObjectMapper mapper) {
        try {
            // carrega arquivo JSON de dentro do classpath (src/main/resources/data/items.json)
            var res = new ClassPathResource("data/items.json");
            // desserializa para lista de Item
            var list = mapper.readValue(res.getInputStream(), new TypeReference<List<Item>>() {});
            // indexa por id e evita mutações posteriores
            this.items = list.stream().collect(Collectors.toUnmodifiableMap(Item::id, it -> it));
        } catch (IOException e) {
            // falha de inicialização é fatal para o repositório
            throw new IllegalStateException("Failed to load items.json", e);
        }
    }

    // retorna os itens existentes preservando a ordem dos ids requisitados
    public List<Item> findAllByIds(List<String> ids) {
        var out = new ArrayList<Item>(ids.size()); // pré-aloca para reduzir realocações
        for (var id : ids) {
            var it = items.get(id); // lookup O(1) no mapa em memória
            if (it != null) out.add(it); // ignora ids inexistentes
        }
        // protege contra modificações externas
        return Collections.unmodifiableList(out);
    }
}
