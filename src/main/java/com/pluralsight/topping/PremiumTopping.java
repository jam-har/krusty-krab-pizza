package com.pluralsight.topping;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean isExtra;

    public PremiumTopping(String name, boolean isExtra) {
        super(name);
        this.isExtra = isExtra;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public BigDecimal getPrice(int size, boolean isExtra) {
        return getPrice(size, isExtra);
    }
}
