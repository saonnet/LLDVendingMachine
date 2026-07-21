package com.saonnet.lld.service;

import com.saonnet.lld.entity.PaymentProcessor;
import com.saonnet.lld.entity.Product;
import com.saonnet.lld.entity.Rack;
import com.saonnet.lld.entity.Transaction;
import com.saonnet.lld.exception.InvalidTransactionException;
import com.saonnet.lld.state.NoMoneyInsertedState;
import com.saonnet.lld.state.VendingMachineState;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VendingMachineManager {

    private List<Transaction> transactionHistory;
    private Transaction currentTransaction;
    private PaymentProcessor processor;
    private InventoryManager inventoryManager;
    private VendingMachineState state;

    public VendingMachineManager() {
        this.transactionHistory = new ArrayList<>();
        this.currentTransaction = new Transaction();
        this.processor = new PaymentProcessor();
        this.inventoryManager = new InventoryManager();
        this.state = new NoMoneyInsertedState();
    }

    public void setState(VendingMachineState state) {
        this.state = state;
    }

    public VendingMachineState getState() {
        return state;
    }

    // used by admin
    public void addRacks(Map<String, Rack> racks) {
        inventoryManager.setRacks(racks);
    }

    // used by admin
    public void addRack(Rack rack) {
        inventoryManager.addRack(rack);
    }

    // step 1
    public void insertMoney(BigDecimal amount) {
        currentTransaction.setAmount(amount);
        processor.addMoney(amount);
    }

    // step 2
    public void chooseProduct(String rackId) {
        Product product = inventoryManager.getProductInRack(rackId);
        currentTransaction.setRack(inventoryManager.getRack(rackId));
        currentTransaction.setProduct(product);
    }

    // step 3 -- confirm and get item
    public void confirmTransaction() {
        try {
            // validate the transaction
            // if enough products are there and user has inserted enough money
            validateTransaction();

            // charge user for item price
            processor.charge(currentTransaction.getProduct().getUnitPrice());

            // dispense the item, assume dispense product is connected to hardware
            inventoryManager.dispenseProduct(currentTransaction.getRack());

            // set the balance amount in current transaction
            // user gets change and his produce based on Transaction
            currentTransaction.setAmount(processor.getChange());

            Transaction completedTransaction = currentTransaction;
            currentTransaction = new Transaction();
            transactionHistory.add(completedTransaction);

            System.out.println(transactionHistory);
        } catch (InvalidTransactionException exception) {
            System.err.println(exception);
        }
    }

    public void cancelTransaction() {
        processor.getChange();
        currentTransaction = new Transaction();
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public InventoryManager getInventoryManager() {
        return inventoryManager;
    }


    private void validateTransaction() throws InvalidTransactionException {
        if(currentTransaction.getRack() == null || currentTransaction.getRack().isEmpty()) {
            throw new InvalidTransactionException("Invalid rack or no product in rack :(");
        } else if(currentTransaction.getProduct() == null) {
            throw new InvalidTransactionException("Invalid product or product not selected");
        } else if(currentTransaction.getProduct().getUnitPrice().compareTo(currentTransaction.getAmount()) > 0) {
            throw new InvalidTransactionException("Insufficient amount added");
        }
    }
}
