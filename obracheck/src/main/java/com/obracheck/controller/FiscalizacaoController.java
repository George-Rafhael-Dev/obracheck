
package com.obracheck.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.obracheck.config.model.Fiscalizacao;
import com.obracheck.dto.FiscalizacaoRequestDTO;
import com.obracheck.dto.FiscalizacaoResponseDTO;
import com.obracheck.service.FiscalizacaoService;

@RestController
@RequestMapping("/api/fiscalizacoes")
@CrossOrigin(origins = "*")
public class FiscalizacaoController {

    private final FiscalizacaoService service;

    public FiscalizacaoController(FiscalizacaoService service) {
        this.service = service;
    }

    // Converter entidade para DTO de resposta
    private FiscalizacaoResponseDTO converter(Fiscalizacao f) {

        return new FiscalizacaoResponseDTO(
                f.getId(),
                f.getDataFiscalizacao(),
                f.getDescricao(),
                f.getSituacaoEncontrada(),
                f.getObservacoes(),
                f.getUsuario().getId(),
                f.getObra().getId()
        );
    }

    // Listar todas as fiscalizações
    @GetMapping
    public ResponseEntity<List<FiscalizacaoResponseDTO>> listarTodas() {

        List<FiscalizacaoResponseDTO> resultado =
                service.listarTodas()
                        .stream()
                        .map(this::converter)
                        .toList();

        return ResponseEntity.ok(resultado);
    }

    // Buscar fiscalização por ID
    @GetMapping("/{id}")
    public ResponseEntity<FiscalizacaoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        Fiscalizacao fiscalizacao = service.buscarPorId(id);

        return ResponseEntity.ok(converter(fiscalizacao));
    }

    // Buscar fiscalizações de uma obra
    @GetMapping("/obra/{obraId}")
    public ResponseEntity<List<FiscalizacaoResponseDTO>> listarPorObra(
            @PathVariable Long obraId) {

        List<FiscalizacaoResponseDTO> resultado =
                service.listarPorObra(obraId)
                        .stream()
                        .map(this::converter)
                        .toList();

        return ResponseEntity.ok(resultado);
    }

    // Buscar fiscalizações de um usuário
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<FiscalizacaoResponseDTO>> listarPorUsuario(
            @PathVariable Long usuarioId) {

        List<FiscalizacaoResponseDTO> resultado =
                service.listarPorUsuario(usuarioId)
                        .stream()
                        .map(this::converter)
                        .toList();

        return ResponseEntity.ok(resultado);
    }

    // Cadastrar fiscalização
    @PostMapping
    public ResponseEntity<FiscalizacaoResponseDTO> cadastrar(
            @RequestBody FiscalizacaoRequestDTO dados) {

        Fiscalizacao fiscalizacao = service.cadastrar(dados);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(converter(fiscalizacao));
    }

    // Atualizar fiscalização
    @PutMapping("/{id}")
    public ResponseEntity<FiscalizacaoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody FiscalizacaoRequestDTO dados) {

        Fiscalizacao fiscalizacao = service.atualizar(id, dados);

        return ResponseEntity.ok(converter(fiscalizacao));
    }

    // Excluir fiscalização
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
