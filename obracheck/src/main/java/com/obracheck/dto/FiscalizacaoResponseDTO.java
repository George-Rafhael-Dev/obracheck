
package com.obracheck.dto;

import java.time.LocalDate;

public class FiscalizacaoResponseDTO {

    private Long id;
    private LocalDate dataFiscalizacao;
    private String descricao;
    private String situacaoEncontrada;
    private String observacoes;
    private Long usuarioId;
    private Long obraId;

    public FiscalizacaoResponseDTO() {
    }

    public FiscalizacaoResponseDTO(
            Long id,
            LocalDate dataFiscalizacao,
            String descricao,
            String situacaoEncontrada,
            String observacoes,
            Long usuarioId,
            Long obraId) {

        this.id = id;
        this.dataFiscalizacao = dataFiscalizacao;
        this.descricao = descricao;
        this.situacaoEncontrada = situacaoEncontrada;
        this.observacoes = observacoes;
        this.usuarioId = usuarioId;
        this.obraId = obraId;
    }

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
