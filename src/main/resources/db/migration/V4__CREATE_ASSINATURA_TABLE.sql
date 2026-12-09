CREATE TABLE assinatura (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    endpoint_id    BIGINT  NOT NULL,
    tipo_evento_id BIGINT  NOT NULL,
    ativa          BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_assinatura_endpoint    FOREIGN KEY (endpoint_id)    REFERENCES endpoint (id),
    CONSTRAINT fk_assinatura_tipo_evento FOREIGN KEY (tipo_evento_id) REFERENCES tb_tipo_evento (id),
    CONSTRAINT uk_assinatura_endpoint_tipo UNIQUE (endpoint_id, tipo_evento_id)
);

CREATE INDEX idx_assinatura_tipo_evento_id ON assinatura (tipo_evento_id);