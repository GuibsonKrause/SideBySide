package br.com.meli.dev.challenge.items;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest // sobe o contexto inteiro (repo lê o JSON real do classpath)
@AutoConfigureMockMvc // injeta MockMvc para testes HTTP sem subir porta real
class ItemControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void items_ok() throws Exception {
        // busca dois itens por id e valida ordem e conteúdo básico
        mvc.perform(get("/api/v1/items").param("ids","1,2"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.items[0].id").value("1"))
                .andExpect(jsonPath("$.items[1].id").value("2"));
    }

    @Test
    void compare_ok() throws Exception {
        // comparação entre 2 itens deve conter a matriz de specs
        mvc.perform(get("/api/v1/items/compare").param("ids","1,2"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                // exemplo: linha "Display" contém coluna do item "1"
                .andExpect(jsonPath("$.comparison.Display.1").exists());
    }

    @Test
    void compare_bad_request_when_single_id() throws Exception {
        // regra de negócio: comparação exige ao menos 2 ids
        mvc.perform(get("/api/v1/items/compare").param("ids","1"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").exists())
                .andExpect(jsonPath("$.detail").value("At least two ids required"));
    }

    @Test
    void items_not_found_returns_404() throws Exception {
        // quando nenhum id é encontrado, serviço lança NotFound -> ProblemDetail 404
        mvc.perform(get("/api/v1/items").param("ids","9999"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.title").value("Not Found"))
                .andExpect(jsonPath("$.detail").value("Items not found"));
    }

    @Test
    void invalid_ids_pattern_returns_400() throws Exception {
        // validação do @Pattern no RequestParam (caractere inválido '#')
        mvc.perform(get("/api/v1/items").param("ids","1,#,2"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.title").value("Bad Request"));
    }
}
