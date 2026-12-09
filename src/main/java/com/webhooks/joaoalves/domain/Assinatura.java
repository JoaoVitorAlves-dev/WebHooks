package com.webhooks.joaoalves.domain;

import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Table(name = "tb_assinaturas")
@Builder
public class Assinatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "endpoints_id", nullable = false)
    private Endpoint endpoint;

    @ManyToOne
    @JoinColumn(name = "tipo_evento_id")
    private TipoEvento tipoEvento;

    @Column(nullable = false)
    private Boolean ativa = true;

    public Assinatura() {
    }

    public Assinatura(Long id, Endpoint endpoint, TipoEvento tipoEvento, Boolean ativa) {
        this.id = id;
        this.endpoint = endpoint;
        this.tipoEvento = tipoEvento;
        this.ativa = ativa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Endpoint getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(Endpoint endpoint) {
        this.endpoint = endpoint;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public Boolean getAtiva() {
        return ativa;
    }

    public void setAtiva(Boolean ativa) {
        this.ativa = ativa;
    }
}
