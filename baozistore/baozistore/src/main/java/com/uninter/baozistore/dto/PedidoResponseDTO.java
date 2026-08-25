package com.uninter.baozistore.dto;

import com.uninter.baozistore.model.Pedido;

import java.math.BigDecimal;

/**
 * Dados que a API devolve ao consultar um pedido, ja com o nome do
 * cliente/produto e o valor total calculado (preco x quantidade).
 */
public class PedidoResponseDTO {

    private Long id;
    private Long clienteId;
    private String clienteNome;
    private Long produtoId;
    private String produtoNome;
    private BigDecimal precoUnitario;
    private Integer quantidade;
    private BigDecimal valorTotal;

    public PedidoResponseDTO() {
    }

    public PedidoResponseDTO(Pedido pedido) {
        this.id = pedido.getId();
        this.clienteId = pedido.getCliente().getId();
        this.clienteNome = pedido.getCliente().getNome();
        this.produtoId = pedido.getProduto().getId();
        this.produtoNome = pedido.getProduto().getNome();
        this.precoUnitario = pedido.getProduto().getPreco();
        this.quantidade = pedido.getQuantidade();
        this.valorTotal = pedido.getProduto().getPreco().multiply(BigDecimal.valueOf(pedido.getQuantidade()));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public String getProdutoNome() {
        return produtoNome;
    }

    public void setProdutoNome(String produtoNome) {
        this.produtoNome = produtoNome;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }
}
