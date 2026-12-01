package com.pluralsight.topping;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean isExtra;

    public PremiumTopping(String name, boolean isExtra) {
        super(name);
        this.isExtra = isExtra;
    }

    @Override
    public BigDecimal getPrice(int size) {
        return super.getPrice(size);
    }
}
