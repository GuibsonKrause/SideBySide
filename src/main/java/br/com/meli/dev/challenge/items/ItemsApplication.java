package br.com.meli.dev.challenge.items;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Metadados do Swagger/OpenAPI exibidos no Swagger UI
@io.swagger.v3.oas.annotations.OpenAPIDefinition(
        info = @io.swagger.v3.oas.annotations.info.Info(
                title = "Item Comparison API",
                version = "1.0.0",
                description = "API para busca e comparação de itens"
        )
)
@SpringBootApplication // ponto de entrada; habilita autoconfig e component scan a partir deste pacote
public class ItemsApplication {
    public static void main(String[] args) {
        // inicializa o contexto Spring e sobe o servidor embutido
        SpringApplication.run(ItemsApplication.class, args);
    }
}
