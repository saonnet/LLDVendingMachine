package com.saonnet.lld.facade;

import com.saonnet.lld.entity.Rack;
import com.saonnet.lld.entity.Transaction;
import com.saonnet.lld.service.VendingMachineManager;

import java.math.BigDecimal;
import java.util.Map;

public class VendingMachine {

    private VendingMachineManager vendingMachineManager;

    public VendingMachine() {
        this.vendingMachineManager = new VendingMachineManager();
    }

    // used by admin
    public void addRacks(Map<String, Rack> racks) {
        vendingMachineManager.addRacks(racks);
    }

    // used by admin
    public void addRack(Rack rack) {
        vendingMachineManager.addRack(rack);
    }

    public void insertMoney(BigDecimal amount) {
        try {
            vendingMachineManager.getState().insertMoney(vendingMachineManager, amount);
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void chooseProduct(String rackId) {
        try {
            vendingMachineManager.getState().chooseProduct(vendingMachineManager, rackId);
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void confirmTransaction() {
        try {
            vendingMachineManager.getState().dispenseProduct(vendingMachineManager);
        } catch (Exception e) {
            System.err.println(e);
        }
    }

    public void displayProducts() {
        System.out.println(vendingMachineManager.getInventoryManager());
    }
}
