# api-base

API base em Spring Boot 3 (Java 21) com banco H2 e JPA.

## Como rodar

```bash
mvn spring-boot:run
```

- API: http://localhost:8080/api/items
- Console do H2: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:file:./data/apidb`
  - User: `sa` / senha: vazia

## Endpoints de exemplo (`/api/items`)

| Metodo | Rota              | O que faz        |
|--------|-------------------|------------------|
| GET    | /api/items        | lista todos      |
| GET    | /api/items/{id}   | busca por id     |
| POST   | /api/items        | cria             |
| PUT    | /api/items/{id}   | atualiza         |
| DELETE | /api/items/{id}   | remove           |

```bash
curl -X POST localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"nome":"Teste","descricao":"primeiro item"}'

curl localhost:8080/api/items
```

## Adicionando suas coisas

Copie o pacote `com.example.apibase.item` (entidade + repository + controller),
renomeie e ajuste os campos. As tabelas sao criadas automaticamente
(`spring.jpa.hibernate.ddl-auto=update`).

Quando nao precisar mais do exemplo, basta apagar o pacote `item`.

## Banco

Por padrao o H2 grava em arquivo (`./data/apidb`), entao os dados sobrevivem a reinicios.
Para banco volatil, troque a URL em `application.properties` por `jdbc:h2:mem:apidb`.
