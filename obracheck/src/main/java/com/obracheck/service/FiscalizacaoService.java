
package com.obracheck.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import jakarta.persistence.EntityManager;

import com.obracheck.config.model.Fiscalizacao;
import com.obracheck.config.model.Obra;
import com.obracheck.config.model.Usuario;

import com.obracheck.dto.FiscalizacaoRequestDTO;
import com.obracheck.repository.FiscalizacaoRepository;

@Service
public class FiscalizacaoService {

    private final FiscalizacaoRepository repository;
    private final EntityManager entityManager;

    public FiscalizacaoService(
            FiscalizacaoRepository repository,
            EntityManager entityManager) {

        this.repository = repository;
        this.entityManager = entityManager;
    }

    // Listar todas as fiscalizações
    @Transactional(readOnly = true)
    public List<Fiscalizacao> listarTodas() {
        return repository.findAll();
    }

    // Buscar fiscalização por ID
    @Transactional(readOnly = true)
    public Fiscalizacao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Fiscalização não encontrada"));
    }

    // Listar fiscalizações de uma obra
    @Transactional(readOnly = true)
    public List<Fiscalizacao> listarPorObra(Long obraId) {
        return repository.findByObra_Id(obraId);
    }

    // Listar fiscalizações de um usuário
    @Transactional(readOnly = true)
    public List<Fiscalizacao> listarPorUsuario(Long usuarioId) {
        return repository.findByUsuario_Id(usuarioId);
    }

    // Cadastrar fiscalização
    @Transactional
    public Fiscalizacao cadastrar(FiscalizacaoRequestDTO dados) {

        Fiscalizacao fiscalizacao = new Fiscalizacao();

        fiscalizacao.setDataFiscalizacao(
                dados.getDataFiscalizacao());

        fiscalizacao.setDescricao(dados.getDescricao());

        fiscalizacao.setSituacaoEncontrada(
                dados.getSituacaoEncontrada());

        fiscalizacao.setObservacoes(dados.getObservacoes());

        Obra obra = entityManager.getReference(
                Obra.class, dados.getObraId());

        Usuario usuario = entityManager.getReference(
                Usuario.class, dados.getUsuarioId());

        fiscalizacao.setObra(obra);
        fiscalizacao.setUsuario(usuario);

        return repository.save(fiscalizacao);
    }

    // Atualizar fiscalização
    @Transactional
    public Fiscalizacao atualizar(
            Long id, FiscalizacaoRequestDTO dados) {

        Fiscalizacao fiscalizacao = buscarPorId(id);

        fiscalizacao.setDataFiscalizacao(
                dados.getDataFiscalizacao());

        fiscalizacao.setDescricao(dados.getDescricao());

        fiscalizacao.setSituacaoEncontrada(
                dados.getSituacaoEncontrada());

        fiscalizacao.setObservacoes(dados.getObservacoes());

        Obra obra = entityManager.getReference(
                Obra.class, dados.getObraId());

        Usuario usuario = entityManager.getReference(
                Usuario.class, dados.getUsuarioId());

        fiscalizacao.setObra(obra);
        fiscalizacao.setUsuario(usuario);

        return repository.save(fiscalizacao);
    }

    // Excluir fiscalização
    @Transactional
    public void excluir(Long id) {

        Fiscalizacao fiscalizacao = buscarPorId(id);

        repository.delete(fiscalizacao);
    }
}
