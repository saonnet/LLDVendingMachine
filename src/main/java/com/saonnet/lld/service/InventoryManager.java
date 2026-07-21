package com.saonnet.lld.service;

import com.saonnet.lld.entity.Product;
import com.saonnet.lld.entity.Rack;

import java.util.HashMap;
import java.util.Map;

public class InventoryManager {

    private Map<String, Rack> racks;

    public InventoryManager() {
        this.racks = new HashMap<>();
    }

    public Product dispenseProduct(Rack rack) {
        Product product = null;
        if(rack == null || rack.isEmpty()) {
            throw new IllegalStateException("Chosen rack is invalid or is empty");
        }

        product = rack.getProduct();
        rack.setAvailableQuantity(rack.getAvailableQuantity() - 1);
        return product;
    }

    public void setRacks(Map<String, Rack> racks) {
        this.racks = racks;
    }

    public Map<String, Rack> getRacks() {
        return racks;
    }

    // works for updates too
    public void addRack(Rack rack) {
        racks.put(rack.getRackId(), rack);
    }

    public Rack getRack(String rackId) {
        return racks.get(rackId);
    }

    public Product getProductInRack(String rackId) {
        return racks.get(rackId) != null ? racks.get(rackId).getProduct() : null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for(Rack rack : racks.values()) {
            sb.append(rack).append("\n");
        }
        return sb.toString();
    }
}
