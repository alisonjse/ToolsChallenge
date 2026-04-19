package br.com.toolschallenge.controller;

import br.com.toolschallenge.dto.TransacaoRequest;
import br.com.toolschallenge.dto.TransacaoResponse;
import br.com.toolschallenge.service.PagamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    public PagamentoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping
    public ResponseEntity<TransacaoResponse> realizarPagamento(@Valid @RequestBody TransacaoRequest request) {
        return ResponseEntity.ok(pagamentoService.processarPagamento(request));
    }

    @PostMapping("/estornos/{id}")
    public ResponseEntity<TransacaoResponse> estornar(@PathVariable String id) {
        return ResponseEntity.ok(pagamentoService.estornarTransacao(id));
    }

    @GetMapping("/consultas")
    public ResponseEntity<List<TransacaoResponse>> listar() {
        return ResponseEntity.ok(pagamentoService.listarTransacoes());
    }

    @GetMapping("/consultas/{id}")
    public ResponseEntity<TransacaoResponse> consultar(@PathVariable String id) {
        return ResponseEntity.ok(pagamentoService.consultarPorId(id));
    }
}

