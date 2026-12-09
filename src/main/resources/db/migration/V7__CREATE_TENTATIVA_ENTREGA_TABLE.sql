CREATE TABLE tentativa_entrega (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    entrega_id   BIGINT       NOT NULL,
    numero       INTEGER      NOT NULL,
    status_http  INTEGER,
    erro         VARCHAR(500),
    duracao_ms   BIGINT       NOT NULL,
    executada_em TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tentativa_entrega FOREIGN KEY (entrega_id) REFERENCES entrega (id),
    CONSTRAINT uk_tentativa_entrega_numero UNIQUE (entrega_id, numero)
);