# 📚 Biblioteca Pessoal

API REST para organizar a leitura pessoal: cadastre autores e livros e acompanhe o andamento de cada leitura (não iniciado, em andamento ou concluído), com data de início e de término. O projeto inclui um front-end simples em HTML/JS servido pela própria aplicação.

## ✨ Funcionalidades

- CRUD completo de **autores** e **livros**
- Relacionamento entre autor e livros (um autor, vários livros)
- Status de leitura: `NAO_INICIADO`, `EM_ANDAMENTO`, `CONCLUIDO`
- Datas de início e fim de cada leitura
- Banco versionado com migrations do **Flyway**
- Documentação interativa com **Swagger (springdoc-openapi)**
- Front-end em HTML/JavaScript consumindo a API

## 🏗️ Estrutura

Arquitetura em camadas, com DTOs e mapeamento automático entre entidade e DTO:

```
Controller → Service → Repository → PostgreSQL
     ↕
  DTO ⇄ Mapper (MapStruct) ⇄ Entity
```

## 🔗 Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/autor` | Cadastra um autor |
| `GET` | `/autor` | Lista os autores |
| `GET` | `/autor/{id}` | Busca autor por id |
| `PUT` | `/autor/{id}` | Atualiza um autor |
| `DELETE` | `/autor/{id}` | Remove um autor |
| `POST` | `/livro` | Cadastra um livro |
| `GET` | `/livro` | Lista os livros |
| `GET` | `/livro/{id}` | Busca livro por id |
| `PUT` | `/livro/{id}` | Atualiza um livro |
| `DELETE` | `/livro/{id}` | Remove um livro |

## 🛠️ Tecnologias

- Java 17
- Spring Boot, Spring Web, Spring Data JPA
- PostgreSQL + Flyway
- MapStruct e Lombok
- springdoc-openapi (Swagger UI)
- HTML, CSS e JavaScript

## ▶️ Como executar

1. Crie um banco PostgreSQL chamado `biblioteca_db` (a configuração padrão usa a porta `5433`) e ajuste as credenciais em `src/main/resources/application.properties`.
2. Rode a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
3. O Flyway cria as tabelas automaticamente.
4. Acesse:
   - Swagger: `http://localhost:8080/swagger-ui.html`
   - Front-end: `http://localhost:8080/biblioteca.html`
