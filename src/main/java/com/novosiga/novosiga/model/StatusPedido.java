package com.novosiga.novosiga.model;

public enum StatusPedido {
    CARRINHO("Carrinho"),
    PENDENTE("Pedido feito"),
    CONFIRMADO("Confirmado"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}