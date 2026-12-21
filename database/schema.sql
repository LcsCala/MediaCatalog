-- Execute no banco catalogo_midia como catalogo_user.
CREATE TABLE item_midia (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor_diretor VARCHAR(150),
    ano_lancamento INTEGER,
    genero VARCHAR(100),
    sinopse TEXT,
    tipo_midia VARCHAR(10) NOT NULL,
    CHECK (tipo_midia IN ('LIVRO', 'FILME', 'SERIE'))
);
