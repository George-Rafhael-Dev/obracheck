package com.obracheck.dto;

import java.time.LocalDate;

public class DenunciaResponseDTO {

    private Long id;
    private String titulo;
    private String descricao;
    private String tipoProblema;
    private String endereco;
    private String bairro;
    private String status;
    private LocalDate dataRegistro;
    private Long usuarioId;
    private Long obraId;

    public DenunciaResponseDTO() {
    }

    public DenunciaResponseDTO(Long id, String titulo, String descricao,
            String tipoProblema, String endereco, String bairro,
            String status, LocalDate dataRegistro,
            Long usuarioId, Long obraId) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipoProblema = tipoProblema;
        this.endereco = endereco;
        this.bairro = bairro;
        this.status = status;
        this.dataRegistro = dataRegistro;
        this.usuarioId = usuarioId;
        this.obraId = obraId;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getTipoProblema() {
        return tipoProblema;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getBairro() {
        return bairro;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDataRegistro() {
        return dataRegistro;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public Long getObraId() {
        return obraId;
    }
}
