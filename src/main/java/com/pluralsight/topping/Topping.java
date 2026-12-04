package com.pluralsight.topping;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public Topping(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice(int size);

    public String getDescription() {
        return name;
    }
}
