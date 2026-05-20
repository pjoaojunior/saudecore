CREATE TABLE usuario (
    id              BIGSERIAL       PRIMARY KEY,
    nome            VARCHAR(100)    NOT NULL,
    email           VARCHAR(150)    NOT NULL UNIQUE,
    senha           VARCHAR(255)    NOT NULL,
    perfil          VARCHAR(30)     NOT NULL,
    ativo           BOOLEAN         NOT NULL DEFAULT TRUE,
    criado_em       TIMESTAMP       NOT NULL,
    atualizado_em   TIMESTAMP,
    criado_por      VARCHAR(150),
    atualizado_por  VARCHAR(150)
);