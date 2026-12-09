CREATE TABLE entrega (
    id                   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    evento_id            BIGINT      NOT NULL,
    endpoint_id          BIGINT      NOT NULL,
    status               VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    tentativas           INTEGER     NOT NULL DEFAULT 0,
    proxima_tentativa_em TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version              BIGINT      NOT NULL DEFAULT 0,
    criada_em            TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_entrega_evento   FOREIGN KEY (evento_id)   REFERENCES evento (id),
    CONSTRAINT fk_entrega_endpoint FOREIGN KEY (endpoint_id) REFERENCES endpoint (id),
    CONSTRAINT uk_entrega_evento_endpoint UNIQUE (evento_id, endpoint_id),
    CONSTRAINT ck_entrega_status CHECK (status IN ('PENDENTE', 'EM_PROCESSAMENTO', 'ENTREGUE', 'DEAD_LETTER'))
);

CREATE INDEX idx_entrega_endpoint_id ON entrega (endpoint_id);
CREATE INDEX idx_entrega_pendentes ON entrega (proxima_tentativa_em) WHERE status = 'PENDENTE';