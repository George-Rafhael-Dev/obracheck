package com.obracheck.controller;

import com.obracheck.dto.DenunciaRequestDTO;
import com.obracheck.dto.DenunciaResponseDTO;
import com.obracheck.service.DenunciaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/denuncias")
@CrossOrigin(origins = "*")
public class DenunciaController {

    private final DenunciaService service;

    public DenunciaController(DenunciaService service) {
        this.service = service;
    }

    // Listar todas as denúncias
    @GetMapping
    public ResponseEntity<List<DenunciaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    // Buscar denúncia por ID
    @GetMapping("/{id}")
    public ResponseEntity<DenunciaResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // Cadastrar denúncia
    @PostMapping
    public ResponseEntity<DenunciaResponseDTO> cadastrar(
            @RequestBody DenunciaRequestDTO dto) {

        DenunciaResponseDTO denuncia = service.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(denuncia);
    }

    // Atualizar denúncia
    @PutMapping("/{id}")
    public ResponseEntity<DenunciaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody DenunciaRequestDTO dto) {

        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    // Excluir denúncia
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }

    // Filtrar denúncias
    @GetMapping("/filtros")
    public ResponseEntity<List<DenunciaResponseDTO>> filtrar(

            @RequestParam(required = false) String bairro,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String tipoProblema,
            @RequestParam(required = false) Long usuarioId,
            @RequestParam(required = false) Long obraId) {

        return ResponseEntity.ok(
                service.filtrar(
                        bairro,
                        status,
                        tipoProblema,
                        usuarioId,
                        obraId
                )
        );
    }
}
