package com.saonnet.lld.entity;

import java.math.BigDecimal;

public class PaymentProcessor {

    private BigDecimal balance = BigDecimal.ZERO;

    public void addMoney(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void charge(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    public BigDecimal getChange() {
        BigDecimal change = balance;
        balance = BigDecimal.ZERO;
        return change;
    }

    public BigDecimal getBalance() {
        return balance;
    }

}
