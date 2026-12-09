CREATE TABLE endpoint (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id BIGINT       NOT NULL,
    url        VARCHAR(255) NOT NULL,
    secret     VARCHAR(255) NOT NULL,
    descricao  VARCHAR(255),
    ativo      BOOLEAN      NOT NULL DEFAULT TRUE,
    criado_em  TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_endpoint_usuario FOREIGN KEY (usuario_id) REFERENCES tb_usuarios (id)
);

CREATE INDEX idx_endpoint_usuario_id ON endpoint (usuario_id);