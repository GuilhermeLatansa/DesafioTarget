package com.example.desafiotarget.controller;

import com.example.desafiotarget.dto.*;
import com.example.desafiotarget.model.Produto;
import com.example.desafiotarget.service.DesafioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DesafioController {

    private final DesafioService desafioService;

    public DesafioController(DesafioService desafioService) {
        this.desafioService = desafioService;
    }

    @PostMapping("/comissao")
    public ResponseEntity<Map<String, Double>> calcularComissoes(@RequestBody ListaVendasDTO vendasDto) {
        Map<String, Double> resultado = desafioService.calcularComissoes(vendasDto.getVendas());
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/estoque")
    public ResponseEntity<List<Produto>> listarEstoque() {
        return ResponseEntity.ok(desafioService.listarEstoque());
    }

    @PostMapping("/estoque/movimentar")
    public ResponseEntity<ResultadoMovimentacao> movimentarEstoque(@RequestBody MovimentacaoDTO movimentacao) {
        try {
            ResultadoMovimentacao resultado = desafioService.movimentarEstoque(movimentacao);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/juros")
    public ResponseEntity<ResultadoJurosDTO> calcularJuros(@RequestBody CalculoJurosRequest request) {
        ResultadoJurosDTO resultado = desafioService.calcularJuros(request);
        return ResponseEntity.ok(resultado);
    }
}