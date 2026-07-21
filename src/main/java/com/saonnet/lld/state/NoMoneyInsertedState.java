package com.saonnet.lld.state;

import com.saonnet.lld.service.VendingMachineManager;
import com.saonnet.lld.exception.InvalidStateException;

import java.math.BigDecimal;

public class NoMoneyInsertedState implements VendingMachineState {

    @Override
    public void insertMoney(VendingMachineManager vm, BigDecimal amount) throws InvalidStateException {
        vm.insertMoney(amount);
        vm.setState(new MoneyInsertedState());
    }

    @Override
    public void chooseProduct(VendingMachineManager vm,String productId) throws InvalidStateException {
        throw new InvalidStateException("Cannot choose product until money is inserted.");
    }

    @Override
    public void dispenseProduct(VendingMachineManager vm) throws InvalidStateException {
        throw new InvalidStateException("Cannot dispense product until money is inserted seand product is cho.");
    }

    @Override
    public String getStateDescription() {
        return "Please insert required amount.";
    }
}
