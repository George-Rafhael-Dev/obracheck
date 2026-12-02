
package com.obracheck.config.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "fiscalizacoes")
public class Fiscalizacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataFiscalizacao;

    private String descricao;

    private String situacaoEncontrada;

    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "obra_id")
    private Obra obra;

    // Construtor vazio
    public Fiscalizacao() {
    }

    // Construtor completo
    public Fiscalizacao(Long id, LocalDate dataFiscalizacao,
            String descricao, String situacaoEncontrada,
            String observacoes, Usuario usuario, Obra obra) {

        this.id = id;
        this.dataFiscalizacao = dataFiscalizacao;
        this.descricao = descricao;
        this.situacaoEncontrada = situacaoEncontrada;
        this.observacoes = observacoes;
        this.usuario = usuario;
        this.obra = obra;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataFiscalizacao() {
        return dataFiscalizacao;
    }

    public void setDataFiscalizacao(LocalDate dataFiscalizacao) {
        this.dataFiscalizacao = dataFiscalizacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getSituacaoEncontrada() {
        return situacaoEncontrada;
    }

    public void setSituacaoEncontrada(String situacaoEncontrada) {
        this.situacaoEncontrada = situacaoEncontrada;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Obra getObra() {
        return obra;
    }

    public void setObra(Obra obra) {
        this.obra = obra;
    }
}
