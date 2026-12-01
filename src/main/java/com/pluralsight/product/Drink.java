package com.pluralsight.product;

import java.math.BigDecimal;

public class Drink implements Product {
    private String flavor;
    private int size;

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }

    @Override
    public String getDescription() {
        return "Drink: " + flavor + " $" + getPrice(size);
    }
}
