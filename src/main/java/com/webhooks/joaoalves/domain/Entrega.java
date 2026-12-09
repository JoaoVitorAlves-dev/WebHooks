package com.webhooks.joaoalves.domain;

import com.webhooks.joaoalves.domain.roles.StatusEntrega;
import jakarta.persistence.*;
import lombok.Builder;

import java.time.Instant;

@Entity
@Table(name = "tb_entregas")
@Builder
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "evento_id", nullable = false)
    private Evento evento;

    @ManyToOne
    @JoinColumn(name = "endpoint_id", nullable = false)
    private Endpoint endpoint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEntrega status;

    @Column(nullable = false)
    private Integer tentativas;

    @Column(nullable = false, name = "proximas_tentavias_em")
    private Integer proximasTentativaEm;

    @Version
    @Column(nullable = false)
    private Long version;

    @Column(nullable = false, name = "criada_em")
    private Instant criadaEm;

    public Entrega() {
    }

    public Entrega(Long id, Evento evento, Endpoint endpoint, StatusEntrega status, Integer tentativas, Integer proximasTentativaEm, Long version, Instant criadaEm) {
        this.id = id;
        this.evento = evento;
        this.endpoint = endpoint;
        this.status = status;
        this.tentativas = tentativas;
        this.proximasTentativaEm = proximasTentativaEm;
        this.version = version;
        this.criadaEm = criadaEm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Evento getEvento() {
        return evento;
    }

    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public Endpoint getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(Endpoint endpoint) {
        this.endpoint = endpoint;
    }

    public StatusEntrega getStatus() {
        return status;
    }

    public void setStatus(StatusEntrega status) {
        this.status = status;
    }

    public Integer getTentativas() {
        return tentativas;
    }

    public void setTentativas(Integer tentativas) {
        this.tentativas = tentativas;
    }

    public Integer getProximasTentativaEm() {
        return proximasTentativaEm;
    }

    public void setProximasTentativaEm(Integer proximasTentativaEm) {
        this.proximasTentativaEm = proximasTentativaEm;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public Instant getCriadaEm() {
        return criadaEm;
    }

    public void setCriadaEm(Instant criadaEm) {
        this.criadaEm = criadaEm;
    }
}
