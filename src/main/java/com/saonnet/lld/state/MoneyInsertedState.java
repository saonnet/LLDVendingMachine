package com.saonnet.lld.state;

import com.saonnet.lld.service.VendingMachineManager;
import com.saonnet.lld.exception.InvalidStateException;

import java.math.BigDecimal;

public class MoneyInsertedState implements VendingMachineState {

    @Override
    public void insertMoney(VendingMachineManager vm, BigDecimal amount) throws InvalidStateException {
        throw new InvalidStateException("You've already inserted money, please choose your product.");
    }

    @Override
    public void chooseProduct(VendingMachineManager vm,String rackId) throws InvalidStateException {
        vm.chooseProduct(rackId);
        vm.setState(new DispenseState());
    }

    @Override
    public void dispenseProduct(VendingMachineManager vm) throws InvalidStateException {
        throw new InvalidStateException("Cannot dispense product until money is inserted seand product is cho.");
    }

    @Override
    public String getStateDescription() {
        return "Please choose your product.";
    }
}
