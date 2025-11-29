package com.example.desafiotarget.service;

import com.example.desafiotarget.dto.*;
import com.example.desafiotarget.model.Produto;
import com.example.desafiotarget.model.Venda;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class DesafioService {

    // Simulação de Banco de Dados em Memória para o Estoque
    private final Map<Integer, Produto> estoqueDb = new HashMap<>();

    @PostConstruct
    public void init() {
        estoqueDb.put(101, new Produto(101, "Caneta Azul", 150));
        estoqueDb.put(102, new Produto(102, "Caderno Universitário", 75));
        estoqueDb.put(103, new Produto(103, "Borracha Branca", 200));
        estoqueDb.put(104, new Produto(104, "Lápis Preto HB", 320));
        estoqueDb.put(105, new Produto(105, "Marcador de Texto Amarelo", 90));
    }

    // Desafio 1
    public Map<String, Double> calcularComissoes(List<Venda> vendas) {
        Map<String, Double> comissoesPorVendedor = new HashMap<>();

        for (Venda venda : vendas) {
            double valor = venda.getValor();
            double comissao = 0.0;

            if (valor >= 500.0) {
                comissao = valor * 0.05; // 5%
            } else if (valor >= 100.0) {
                comissao = valor * 0.01; // 1%
            }

            comissoesPorVendedor.merge(venda.getVendedor(), comissao, Double::sum);
        }

        comissoesPorVendedor.replaceAll((k, v) -> Math.round(v * 100.0) / 100.0);
        return comissoesPorVendedor;
    }

    // Desafio 2
    public List<Produto> listarEstoque() {
        return new ArrayList<>(estoqueDb.values());
    }

    public ResultadoMovimentacao movimentarEstoque(MovimentacaoDTO mov) {
        Produto produto = estoqueDb.get(mov.getCodigoProduto());

        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado: " + mov.getCodigoProduto());
        }

        int saldoAnterior = produto.getEstoque();
        int novaQuantidade = saldoAnterior + mov.getQuantidade();
        produto.setEstoque(novaQuantidade);

        return new ResultadoMovimentacao(
                UUID.randomUUID(),
                mov.getDescricao(),
                produto.getCodigoProduto(),
                saldoAnterior,
                novaQuantidade
        );
    }

    // Desafio 3
    public ResultadoJurosDTO calcularJuros(CalculoJurosRequest req) {
        LocalDate dataHoje = LocalDate.now();
        long diasAtraso = ChronoUnit.DAYS.between(req.getDataVencimento(), dataHoje);

        double valorOriginal = req.getValorOriginal();
        double valorJuros = 0.0;
        double valorTotal = valorOriginal;
        String mensagem = "Em dia";

        if (diasAtraso > 0) {
            double taxaDiaria = 0.025; // 2.5%
            valorJuros = valorOriginal * taxaDiaria * diasAtraso;
            valorTotal = valorOriginal + valorJuros;
            mensagem = "Vencido há " + diasAtraso + " dias.";
        }

        return new ResultadoJurosDTO(
                valorOriginal,
                valorJuros,
                valorTotal,
                req.getDataVencimento(),
                diasAtraso > 0 ? diasAtraso : 0,
                mensagem
        );
    }
}