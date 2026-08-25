package com.uninter.baozistore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Dados que o cliente da API envia para criar/atualizar um pedido.
 * Ex.: { "clienteId": 1, "produtoId": 1, "quantidade": 3 }
 */
public class PedidoRequestDTO {

    @NotNull(message = "clienteId e obrigatorio")
    private Long clienteId;

    @NotNull(message = "produtoId e obrigatorio")
    private Long produtoId;

    @NotNull(message = "quantidade e obrigatoria")
    @Positive(message = "quantidade deve ser maior que zero")
    private Integer quantidade;

    public PedidoRequestDTO() {
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}
