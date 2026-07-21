package com.saonnet.lld.entity;

import java.math.BigDecimal;

public class Transaction {

    private Rack rack;
    private Product product;
    private BigDecimal amount;

    public Transaction() {}

    public Transaction(Rack rack, Product product, BigDecimal amount) {
        this.rack = rack;
        this.product = product;
        this.amount = amount;
    }

    public Rack getRack() {
        return rack;
    }

    public void setRack(Rack rack) {
        this.rack = rack;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "product=" + product +
                ", amount=" + amount +
                '}';
    }
}
