package com.saonnet.lld.state;

import com.saonnet.lld.service.VendingMachineManager;
import com.saonnet.lld.exception.InvalidStateException;

import java.math.BigDecimal;

public class DispenseState implements VendingMachineState {

    @Override
    public void insertMoney(VendingMachineManager vm, BigDecimal amount) throws InvalidStateException {
        throw new InvalidStateException("You've already inserted money, please choose your product.");
    }

    @Override
    public void chooseProduct(VendingMachineManager vm,String rackId) throws InvalidStateException {
        throw new InvalidStateException("You've already chosen your product. Please continue.");
    }

    @Override
    public void dispenseProduct(VendingMachineManager vm) throws InvalidStateException {
        vm.confirmTransaction();
    }

    @Override
    public String getStateDescription() {
        return "Product dispensed. Please collect your product and don't forget to collect the change";
    }
}
