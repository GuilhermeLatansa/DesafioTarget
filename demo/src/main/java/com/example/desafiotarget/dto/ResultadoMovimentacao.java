package com.example.desafiotarget.dto;

import java.util.UUID;

public class ResultadoMovimentacao {
    private UUID idMovimentacao;
    private String descricaoMovimentacao;
    private int codigoProduto;
    private int saldoAnterior;
    private int novoSaldo;

    public ResultadoMovimentacao(UUID idMovimentacao, String descricaoMovimentacao, int codigoProduto, int saldoAnterior, int novoSaldo) {
        this.idMovimentacao = idMovimentacao;
        this.descricaoMovimentacao = descricaoMovimentacao;
        this.codigoProduto = codigoProduto;
        this.saldoAnterior = saldoAnterior;
        this.novoSaldo = novoSaldo;
    }

    public UUID getIdMovimentacao() {
        return idMovimentacao;
    }

    public String getDescricaoMovimentacao() {
        return descricaoMovimentacao;
    }

    public int getCodigoProduto() {
        return codigoProduto;
    }

    public int getSaldoAnterior() {
        return saldoAnterior;
    }

    public int getNovoSaldo() {
        return novoSaldo;
    }
}