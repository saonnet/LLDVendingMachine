package com.saonnet.lld;

import java.math.BigDecimal;

public class NoMoneyInsertedState implements VendingMachineState {
    @Override
    public void insertMoney(BigDecimal amount) throws InvalidStateException {

    }

    @Override
    public void chooseProduct() throws InvalidStateException {
        throw new InvalidStateException("Cannot choose product until money is inserted.");
    }

    @Override
    public void dispenseProduct() throws InvalidStateException {
        throw new InvalidStateException("Cannot dispense product until money is inserted seand product is cho.");
    }

    @Override
    public String getStateDescription() {
        return "Please insert required amount.";
    }
}
