package com.example.desafiotarget.model;

public class Venda {
    private String vendedor;
    private Double valor;

    public Venda() {}

    public Venda(String vendedor, Double valor) {
        this.vendedor = vendedor;
        this.valor = valor;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}