package com.itb.inf2cm.pizzariac.model.entity;

public class ItemPedido {

    private Long id;
    private boolean codStatus;
    private int quantidade_item;
    private double valorUnitario;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isCodStatus() {
        return codStatus;
    }

    public void setCodStatus(boolean codStatus) {
        this.codStatus = codStatus;
    }

    public int getQuantidade_item() {
        return quantidade_item;
    }

    public void setQuantidade_item(int quantidade_item) {
        this.quantidade_item = quantidade_item;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }
}

