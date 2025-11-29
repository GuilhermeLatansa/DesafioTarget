package com.example.desafiotarget.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class ResultadoJurosDTO {
    private Double valorOriginal;
    private Double valorJuros;
    private Double valorTotal;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dataVencimento;

    private long diasAtraso;
    private String status;

    public ResultadoJurosDTO(Double valorOriginal, Double valorJuros, Double valorTotal, LocalDate dataVencimento, long diasAtraso, String status) {
        this.valorOriginal = valorOriginal;
        this.valorJuros = valorJuros;
        this.valorTotal = valorTotal;
        this.dataVencimento = dataVencimento;
        this.diasAtraso = diasAtraso;
        this.status = status;
    }

    public Double getValorOriginal() { return valorOriginal; }
    public Double getValorJuros() { return valorJuros; }
    public Double getValorTotal() { return valorTotal; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public long getDiasAtraso() { return diasAtraso; }
    public String getStatus() { return status; }
}