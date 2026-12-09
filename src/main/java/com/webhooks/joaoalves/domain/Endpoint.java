package com.webhooks.joaoalves.domain;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.Instant;

@Entity
@Table(name = "tb_endpoints")
@Builder
public class Endpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private String secret;

    private String descricao;

    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(nullable = false)
    private Instant criado_em;

    public Endpoint() {
    }

    public Endpoint(Long id, Usuario usuario, String url, String secret, String descricao, Boolean ativo, Instant criado_em) {
        this.id = id;
        this.usuario = usuario;
        this.url = url;
        this.secret = secret;
        this.descricao = descricao;
        this.ativo = ativo;
        this.criado_em = criado_em;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Instant getCriado_em() {
        return criado_em;
    }

    public void setCriado_em(Instant criado_em) {
        this.criado_em = criado_em;
    }
}
