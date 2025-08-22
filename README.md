# Item Comparison API

Backend para busca e comparação de itens.

## Stack
- Java 17
- Spring Boot 3.3.2
- springdoc-openapi (Swagger UI)
- Persistência simples em JSON local (sem banco de dados)

## Endpoints principais
- **GET /api/v1/items?ids=1,2** → retorna detalhes dos itens informados
- **GET /api/v1/items/compare?ids=1,2,3** → retorna itens + matriz de comparação

## Documentação
- OpenAPI JSON: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)
- Swagger UI: [http://localhost:8080/docs](http://localhost:8080/docs)

## Execução
```bash
mvn clean package -DskipTests
java -jar target/item-comparison-api-1.0.0.jar
```
Acesse: [http://localhost:8080/docs](http://localhost:8080/docs)

## Exemplos rápidos
```bash
curl "http://localhost:8080/api/v1/items?ids=1,2"
curl "http://localhost:8080/api/v1/items/compare?ids=1,2,3"
```

## Decisões técnicas
- Arquitetura em camadas: Controller → Service → Repository
- Dados carregados de arquivo JSON (imutável em runtime)
- Erros padronizados usando Problem Details (RFC 7807)
- Swagger configurado para facilitar exploração da API
- Testes automatizados com Spring Boot + MockMvc

## Testes
```bash
mvn test
```

## Pré-requisitos
- JDK 17+ instalado
- Maven 3.9+
- Porta 8080 livre
- Arquivo `items.json` em `src/main/resources/data/`

# Diagramas e Fluxos da Item Comparison API

## Diagrama ASCII

```text
+-------------------+       +------------------+       +----------------+
|     Client        | HTTP  | Spring MVC Layer | calls |   ItemService  |
| (Swagger/cURL/App)| ----> | (ItemController) | ----> | (use cases)    |
+-------------------+       +------------------+       +----------------+
                                                        |
                                                        v
                                                 +----------------+
                                                 | ItemRepository |
                                                 | (JSON file)    |
                                                 +----------------+
                                                        |
                                                        v
                                              src/main/resources/data/items.json
```

## Fluxo: GET /api/v1/items?ids=1,2

```text
Client
 |
 |-- 1) GET /api/v1/items?ids=1,2
 v
ItemController
 |-- parseIds("1,2")
 |-- service.getItemsByIds(["1","2"])
 v
ItemService
 |-- repo.findAllByIds(["1","2"])
 v
ItemRepository
 |-- lookup no Map<id, Item> (carregado de items.json)
 |-- retorna [Item(1), Item(2)]
 v
ItemService
 |-- valida vazio -> NotFoundException(404) se [] [não ocorre]
 |-- retorna ItemResponse
 v
ItemController -> HTTP 200 + JSON { items: [...] }
```

## Fluxo: GET /api/v1/items/compare?ids=1,2,3

```text
Client
 |
 |-- 1) GET /api/v1/items/compare?ids=1,2,3
 v
ItemController
 |-- parseIds("1,2,3")
 |-- valida size >= 2, senão 400
 |-- service.compare(["1","2","3"])
 v
ItemService
 |-- repo.findAllByIds(["1","2","3"])
 |-- agrega chaves de specs (LinkedHashSet)
 |-- monta matriz spec -> { idItem -> valor ou "" }
 |-- retorna ComparisonResponse(items, comparison)
 v
ItemController -> HTTP 200 + JSON { items: [...], comparison: {...} }
```

## Mermaid

```mermaid
sequenceDiagram
  Client->>Controller: GET /api/v1/items?ids=1,2
  Controller->>Service: getItemsByIds(["1","2"])
  Service->>Repository: findAllByIds(["1","2"])
  Repository-->>Service: [Item1, Item2]
  Service-->>Controller: ItemResponse
  Controller-->>Client: HTTP 200 JSON
```

```mermaid
sequenceDiagram
  Client->>Controller: GET /api/v1/items/compare?ids=1,2,3
  Controller->>Service: compare(["1","2","3"])
  Service->>Repository: findAllByIds(["1","2","3"])
  Repository-->>Service: [Item1, Item2, Item3]
  Service-->>Controller: ComparisonResponse
  Controller-->>Client: HTTP 200 JSON
```
