package com.pluralsight.product;

import java.math.BigDecimal;
import java.util.List;

public class Pizza implements Product {
    private List toppings;
    private List crust;
    private boolean stuffedCrust;
    private int size;

    public Pizza(List toppings, List crust, boolean stuffedCrust, int size) {
        this.toppings = toppings;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.size = size;
    }

    public void addTopping() {};

    @Override
    public BigDecimal getPrice(int size) {
        return null;
    }

    @Override
    public String getDescription() {
        return size + " Pizza: " + crust + " $" + getPrice(size);
    }
}
