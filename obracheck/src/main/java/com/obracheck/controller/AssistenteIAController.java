package com.obracheck.controller;

import com.obracheck.dto.PerguntaIARequest;
import com.obracheck.dto.RespostaIAResponse;
import com.obracheck.service.AssistenteIAService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ia")
@CrossOrigin(origins = "*")
public class AssistenteIAController {

    private final AssistenteIAService assistente;

    public AssistenteIAController(AssistenteIAService assistente) {
        this.assistente = assistente;
    }

    @PostMapping("/perguntar")
    public ResponseEntity<?> perguntar(@RequestBody(required = false) PerguntaIARequest request) {
        if (request == null || request.pergunta() == null || request.pergunta().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Informe uma pergunta."));
        }
        String pergunta = request.pergunta().trim();
        if (pergunta.length() > AssistenteIAService.maxPergunta()) {
            return ResponseEntity.badRequest().body(Map.of("erro", "A pergunta deve ter no máximo 2000 caracteres."));
        }
        try {
            return ResponseEntity.ok(new RespostaIAResponse(assistente.responder(pergunta)));
        } catch (IllegalStateException exception) {
            HttpStatus status = exception.getMessage().contains("não está configurada")
                    ? HttpStatus.SERVICE_UNAVAILABLE : HttpStatus.BAD_GATEWAY;
            return ResponseEntity.status(status).body(Map.of("erro", exception.getMessage()));
        }
    }
}
