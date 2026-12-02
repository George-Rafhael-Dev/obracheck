
package com.obracheck.dto;

import java.time.LocalDate;

public class FiscalizacaoRequestDTO {

    private LocalDate dataFiscalizacao;
    private String descricao;
    private String situacaoEncontrada;
    private String observacoes;
    private Long usuarioId;
    private Long obraId;

    public FiscalizacaoRequestDTO() {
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

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getObraId() {
        return obraId;
    }

    public void setObraId(Long obraId) {
        this.obraId = obraId;
    }
}
