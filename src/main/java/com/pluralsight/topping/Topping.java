package com.pluralsight.topping;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public BigDecimal getPrice(int size) {
        return null;
    }
}
