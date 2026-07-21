package com.saonnet.lld.entity;

public class Rack {

    private String rackId;
    private Product product;
    private int availableQuantity;

    public Rack(String rackId, Product product, int availableQuantity) {
        this.rackId = rackId;
        this.product = product;
        this.availableQuantity = availableQuantity;
    }

    public String getRackId() {
        return rackId;
    }

    public void setRackId(String rackId) {
        this.rackId = rackId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public boolean isEmpty() {
        return availableQuantity == 0;
    }

    @Override
    public String toString() {
        return "Rack{" +
                "rackId='" + rackId + '\'' +
                ", product=" + product +
                ", availableQuantity=" + availableQuantity +
                '}';
    }
}
