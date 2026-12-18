package com.roteiroViagens.RoteiroViagens.dto;

import com.roteiroViagens.RoteiroViagens.enums.EstiloViagem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;


public class ViagemRequest {
    @NotBlank(message = "Destino não pode estar vazio")
    private String destino;
    @NotNull(message = "Orçamento não pode ser nulo")
    @Positive(message = "Orçamento deve ser positivo")
    private BigDecimal orcamento;
    @NotNull(message = "Quantidade de dias não pode ser nula")
    @Positive(message = "Quantidade de dias deve ser positiva")
    private Integer quantidadeDeDias;
    @NotBlank(message = "Moeda não pode estar vazio")
    private String moeda;
    @NotNull(message = "Estilo de viagem não pode ser nulo")
    private EstiloViagem estiloViagem;

    public ViagemRequest() {
    }

    public ViagemRequest(String destino, BigDecimal orcamento, Integer quantidadeDeDias, String moeda, EstiloViagem estiloViagem) {
        this.destino = destino;
        this.orcamento = orcamento;
        this.quantidadeDeDias = quantidadeDeDias;
        this.moeda = moeda;
        this.estiloViagem = estiloViagem;
    }


    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public BigDecimal getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(BigDecimal orcamento) {
        this.orcamento = orcamento;
    }

    public Integer getQuantidadeDeDias() {
        return quantidadeDeDias;
    }

    public void setQuantidadeDeDias(Integer quantidadeDeDias) {
        this.quantidadeDeDias = quantidadeDeDias;
    }

    public String getMoeda() {
        return moeda;
    }

    public void setMoeda(String moeda) {
        this.moeda = moeda;
    }

    public EstiloViagem getEstiloViagem() {
        return estiloViagem;
    }

    public void setEstiloViagem(EstiloViagem estiloViagem) {
        this.estiloViagem = estiloViagem;
    }
}
