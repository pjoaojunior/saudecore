CREATE TABLE paciente (
    id          BIGSERIAL PRIMARY KEY,
    nome        VARCHAR(150) NOT NULL,
    data_nascimento DATE,
    cpf         VARCHAR(14),
    email       VARCHAR(150),
    telefone    VARCHAR(20),
    criado_em   TIMESTAMP NOT NULL DEFAULT NOW()
);