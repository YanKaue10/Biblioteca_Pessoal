CREATE TABLE livros(
    id           SERIAL PRIMARY KEY,
    nome_livro   varchar(255),
    descricao    TEXT,
    data_inicio  DATE,
    data_fim     DATE,
    status_livro varchar(50),
    autor_id     BIGINT,
    CONSTRAINT fk_autor FOREIGN KEY (autor_id) REFERENCES autores (id)
);