package com.example.desafiotarget.dto;

import com.example.desafiotarget.model.Venda;
import java.util.List;

public class ListaVendasDTO {
    private List<Venda> vendas;

    public List<Venda> getVendas() {
        return vendas;
    }

    public void setVendas(List<Venda> vendas) {
        this.vendas = vendas;
    }
}