CREATE TABLE evento (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    usuario_id      BIGINT       NOT NULL,
    tipo_evento_id  BIGINT       NOT NULL,
    payload         JSONB        NOT NULL,
    idempotency_key VARCHAR(255) NOT NULL,
    criado_em       TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_evento_usuario     FOREIGN KEY (usuario_id)     REFERENCES tb_usuarios (id),
    CONSTRAINT fk_evento_tipo_evento FOREIGN KEY (tipo_evento_id) REFERENCES tb_tipo_evento (id),
    CONSTRAINT uk_evento_usuario_idempotency UNIQUE (usuario_id, idempotency_key)
);

CREATE INDEX idx_evento_tipo_evento_id ON evento (tipo_evento_id);