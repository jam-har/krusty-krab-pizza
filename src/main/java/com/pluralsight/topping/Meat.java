package com.pluralsight.topping;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return super.getPrice(size);
    }
}
