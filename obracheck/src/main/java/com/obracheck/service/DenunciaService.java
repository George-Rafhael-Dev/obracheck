package com.obracheck.service;

import com.obracheck.dto.DenunciaRequestDTO;
import com.obracheck.dto.DenunciaResponseDTO;
import com.obracheck.config.model.Denuncia;
import com.obracheck.config.model.Usuario;
import com.obracheck.config.model.Obra;
import com.obracheck.repository.DenunciaRepository;
import com.obracheck.repository.UsuarioRepository;
import com.obracheck.repository.ObraRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class DenunciaService {

    private final DenunciaRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final ObraRepository obraRepository;

    public DenunciaService(
            DenunciaRepository repository,
            UsuarioRepository usuarioRepository,
            ObraRepository obraRepository) {

        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.obraRepository = obraRepository;
    }

    public List<DenunciaResponseDTO> listarTodas() {
        return repository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public DenunciaResponseDTO buscarPorId(Long id) {
        Denuncia denuncia = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Denúncia não encontrada"));

        return converterParaDTO(denuncia);
    }

    @Transactional
    public DenunciaResponseDTO cadastrar(DenunciaRequestDTO dto) {

        Denuncia denuncia = new Denuncia();

        preencherDenuncia(denuncia, dto);

        if (dto.getDataRegistro() == null) {
            denuncia.setDataRegistro(LocalDate.now());
        }

        if (dto.getStatus() == null || dto.getStatus().isBlank()) {
            denuncia.setStatus("Pendente");
        }

        return converterParaDTO(repository.save(denuncia));
    }

    @Transactional
    public DenunciaResponseDTO atualizar(Long id, DenunciaRequestDTO dto) {

        Denuncia denuncia = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Denúncia não encontrada"));

        preencherDenuncia(denuncia, dto);

        return converterParaDTO(repository.save(denuncia));
    }

    @Transactional
    public void excluir(Long id) {

        Denuncia denuncia = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Denúncia não encontrada"));

        repository.delete(denuncia);
    }

    public List<DenunciaResponseDTO> filtrar(
            String bairro,
            String status,
            String tipoProblema,
            Long usuarioId,
            Long obraId) {

        return repository.filtrarDenuncias(
                bairro,
                status,
                tipoProblema,
                usuarioId,
                obraId
        ).stream()
         .map(this::converterParaDTO)
         .toList();
    }

    private void preencherDenuncia(
            Denuncia denuncia,
            DenunciaRequestDTO dto) {

        denuncia.setTitulo(dto.getTitulo());
        denuncia.setDescricao(dto.getDescricao());
        denuncia.setTipoProblema(dto.getTipoProblema());
        denuncia.setEndereco(dto.getEndereco());
        denuncia.setBairro(dto.getBairro());
        denuncia.setStatus(dto.getStatus());

        if (dto.getDataRegistro() != null) {
            denuncia.setDataRegistro(dto.getDataRegistro());
        }

        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

            denuncia.setUsuario(usuario);
        }

        if (dto.getObraId() != null) {
            Obra obra = obraRepository.findById(dto.getObraId())
                    .orElseThrow(() -> new RuntimeException("Obra não encontrada"));

            denuncia.setObra(obra);
        }
    }

    private DenunciaResponseDTO converterParaDTO(Denuncia denuncia) {

        return new DenunciaResponseDTO(
                denuncia.getId(),
                denuncia.getTitulo(),
                denuncia.getDescricao(),
                denuncia.getTipoProblema(),
                denuncia.getEndereco(),
                denuncia.getBairro(),
                denuncia.getStatus(),
                denuncia.getDataRegistro(),
                denuncia.getUsuario() != null
                        ? denuncia.getUsuario().getId() : null,
                denuncia.getObra() != null
                        ? denuncia.getObra().getId() : null
        );
    }
}
