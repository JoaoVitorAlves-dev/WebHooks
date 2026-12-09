CREATE TABLE dead_letter (
    id               BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    entrega_id       BIGINT       NOT NULL UNIQUE,
    motivo           VARCHAR(500) NOT NULL,
    movida_em        TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reprocessada_em  TIMESTAMPTZ,
    CONSTRAINT fk_dead_letter_entrega FOREIGN KEY (entrega_id) REFERENCES entrega (id)
);