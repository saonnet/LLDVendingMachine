package com.saonnet.lld.state;

import com.saonnet.lld.service.VendingMachineManager;
import com.saonnet.lld.exception.InvalidStateException;

import java.math.BigDecimal;

public interface VendingMachineState {

    void insertMoney(VendingMachineManager vm, BigDecimal amount) throws InvalidStateException;
    void chooseProduct(VendingMachineManager vm, String productId) throws InvalidStateException;
    void dispenseProduct(VendingMachineManager vm) throws InvalidStateException;
    String getStateDescription();
}
