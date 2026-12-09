package com.webhooks.joaoalves.domain;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.Instant;

@Entity
@Table(name = "tb_tentativas_entregas")
@Builder
public class TentativaEntrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "entrega_id", nullable = false)
    private Entrega entrega;

    @Column(nullable = false)
    private Integer numero;

    @Column(name = "status_http")
    private Integer statusHttp;

    private String erro;

    @Column(nullable = false, name = "duracao_ms")
    private Long duracaoMs;

    @Column(nullable = false, name = "executada_em")
    private Instant executadaEm;

    public TentativaEntrega() {
    }

    public TentativaEntrega(Long id, Entrega entrega, Integer numero, Integer statusHttp, String erro, Long duracaoMs, Instant executadaEm) {
        this.id = id;
        this.entrega = entrega;
        this.numero = numero;
        this.statusHttp = statusHttp;
        this.erro = erro;
        this.duracaoMs = duracaoMs;
        this.executadaEm = executadaEm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Entrega getEntrega() {
        return entrega;
    }

    public void setEntrega(Entrega entrega) {
        this.entrega = entrega;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getStatusHttp() {
        return statusHttp;
    }

    public void setStatusHttp(Integer statusHttp) {
        this.statusHttp = statusHttp;
    }

    public String getErro() {
        return erro;
    }

    public void setErro(String erro) {
        this.erro = erro;
    }

    public Long getDuracaoMs() {
        return duracaoMs;
    }

    public void setDuracaoMs(Long duracaoMs) {
        this.duracaoMs = duracaoMs;
    }

    public Instant getExecutadaEm() {
        return executadaEm;
    }

    public void setExecutadaEm(Instant executadaEm) {
        this.executadaEm = executadaEm;
    }
}
