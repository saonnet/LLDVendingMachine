package com.saonnet.lld;

import com.saonnet.lld.entity.Product;
import com.saonnet.lld.entity.Rack;
import com.saonnet.lld.facade.VendingMachine;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Product bread = new Product("non-upf-bread", "Bread", BigDecimal.valueOf(10));
        Product roastedAlmonds = new Product("non-upf-roasted-almond", "Roasted Almonds", BigDecimal.valueOf(18));
        Product roastedCashews = new Product("non-upf-roasted-cashew", "Roasted Cashews", BigDecimal.valueOf(20));

        Rack rack1 = new Rack("rack-1", bread, 10);
        Rack rack2 = new Rack("rack-2", roastedAlmonds, 10);
        Rack rack3 = new Rack("rack-3", roastedCashews, 10);

        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.addRack(rack1);
        vendingMachine.addRack(rack2);
        vendingMachine.addRack(rack3);

        vendingMachine.displayProducts();

        vendingMachine.insertMoney(BigDecimal.valueOf(20));
        vendingMachine.chooseProduct("rack-2");
        vendingMachine.confirmTransaction();


    }
}
