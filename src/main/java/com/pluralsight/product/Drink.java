package com.pluralsight.product;

import java.math.BigDecimal;

public class Drink implements Product {
    private String flavor;
    private int size;

    public Drink(String flavor, int size) {
        this.flavor = flavor;
        this.size = size;
    }


/*    public BigDecimal getPrice(int size) {
        BigDecimal price = BigDecimal.ZERO;
        switch(size) {
            case 1 -> price = new BigDecimal("2.00");
            case 2 -> price = new BigDecimal( "2.50");
            case 3 -> price = new BigDecimal("3.00");
        }
        return price;
    }*/

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        switch(size) {
            case 1 -> price = new BigDecimal("2.00");
            case 2 -> price = new BigDecimal( "2.50");
            case 3 -> price = new BigDecimal("3.00");
        }
        return price;
    }

    @Override
    public String getDescription() {
        return "Drink: " + flavor + " $" + getPrice();
    }
}
