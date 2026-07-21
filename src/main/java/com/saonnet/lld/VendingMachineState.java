package com.saonnet.lld;

import java.math.BigDecimal;

public interface VendingMachineState {

    void insertMoney(BigDecimal amount) throws InvalidStateException;
    void chooseProduct() throws InvalidStateException;
    void dispenseProduct() throws InvalidStateException;
    String getStateDescription();
}
