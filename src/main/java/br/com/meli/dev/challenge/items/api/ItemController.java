package br.com.meli.dev.challenge.items.api;

import br.com.meli.dev.challenge.items.api.dto.ComparisonResponse;
import br.com.meli.dev.challenge.items.api.dto.ItemResponse;
import br.com.meli.dev.challenge.items.usecase.ItemService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.List;

@RestController // expõe endpoints REST
@RequestMapping("/api/v1") // prefixo base da API
@Validated
public class ItemController {
    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @GetMapping("/items")
    public ItemResponse items(
            @RequestParam("ids")
            @NotBlank // impede string vazia
            @Pattern(regexp = "^[A-Za-z0-9,\\-]+$") String ids) {
        // converte parâmetro em lista normalizada
        var list = parseIds(ids);
        // delega busca ao serviço
        return service.getItemsByIds(list);
    }

    @GetMapping("/items/compare")
    public ComparisonResponse compare(
            @RequestParam("ids")
            @NotBlank
            @Pattern(regexp = "^[A-Za-z0-9,\\-]+$") String ids) {
        // converte parâmetro em lista normalizada
        var list = parseIds(ids);
        // regra: comparação exige ao menos 2 itens
        if (list.size() < 2)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least two ids required");
        // delega comparação ao serviço
        return service.compare(list);
    }

    // utilitário centralizado para normalizar o parâmetro ids (ex: "1, 2 ,3" -> ["1","2","3"])
    private static List<String> parseIds(String ids) {
        // split, trim e remoção de entradas vazias
        var list = Arrays.stream(ids.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        if (list.isEmpty())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one id required");
        return list;
    }
}
