package com.webhooks.joaoalves.domain;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.Instant;

@Entity
@Table(name = "tb_dead_letter")
@Builder
public class DeadLetter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "entrega_id", nullable = false)
    private Entrega entrega;

    @Column(nullable = false)
    private String motivo;

    @Column(name = "movida_em", nullable = false)
    private String movidaEm;

    @Column(name = "reprocessada_em")
    private Instant reprocessadaEm;

    public DeadLetter() {
    }

    public DeadLetter(Long id, Entrega entrega, String motivo, String movidaEm, Instant reprocessadaEm) {
        this.id = id;
        this.entrega = entrega;
        this.motivo = motivo;
        this.movidaEm = movidaEm;
        this.reprocessadaEm = reprocessadaEm;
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

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getMovidaEm() {
        return movidaEm;
    }

    public void setMovidaEm(String movidaEm) {
        this.movidaEm = movidaEm;
    }

    public Instant getReprocessadaEm() {
        return reprocessadaEm;
    }

    public void setReprocessadaEm(Instant reprocessadaEm) {
        this.reprocessadaEm = reprocessadaEm;
    }
}
