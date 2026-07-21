package com.saonnet.lld;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class VendingMachineManager {

    private List<Transaction> transactionHistory;
    private Transaction currentTransaction;
    private PaymentProcessor processor;
    private InventoryManager inventoryManager;

    public VendingMachineManager() {
        this.transactionHistory = new ArrayList<>();
        this.currentTransaction = new Transaction();
        this.processor = new PaymentProcessor();
        this.inventoryManager = new InventoryManager();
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
    public Transaction confirmTransaction() {
        try {
            // validate the transaction
            // if enough products are there and user has inserted enough money
            validateTransaction();

            // charge user for item price
            processor.charge(currentTransaction.getAmount());

            // dispense the item, assume dispense product is connected to hardware
            inventoryManager.dispenseProduct(currentTransaction.getRack());

            // set the balance amount in current transaction
            // user gets change and his produce based on Transaction
            currentTransaction.setAmount(processor.getChange());

            Transaction completedTransaction = currentTransaction;
            currentTransaction = new Transaction();
            transactionHistory.add(completedTransaction);
            return completedTransaction;
        } catch (InvalidTransactionException exception) {
            System.err.println(exception);
        }
        return null;
    }

    public void cancelTransaction() {
        processor.getChange();
        currentTransaction = new Transaction();
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    private void validateTransaction() throws InvalidTransactionException {
        if(currentTransaction.getRack() == null || currentTransaction.getRack().isEmpty()) {
            throw new InvalidTransactionException("Invalid rack or no product in rack :(");
        } else if(currentTransaction.getProduct() == null) {
            throw new InvalidTransactionException("Invalid product or product not selected");
        } else if(currentTransaction.getProduct().getUnitPrice().compareTo(currentTransaction.getAmount()) < 0) {
            throw new InvalidTransactionException("Insufficient amount added");
        }
    }
}
