package com.pluralsight.topping;

import java.math.BigDecimal;

public class Meat extends PremiumTopping {
    public Meat(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = null;
        switch (size) {
            case 1 -> price = new BigDecimal("0.75");
            case 2 -> price = new BigDecimal("1.50");
            case 3 -> price = new BigDecimal("2.25");
            default -> System.out.println("Pricing error");
        }
        if (isExtra()) {
            switch (size) {
                case 1 -> price = price.add(new BigDecimal("0.50"));
                case 2 -> price = price.add(new BigDecimal("1.00"));
                case 3 -> price = price.add(new BigDecimal("1.50"));
                default -> System.out.println("Pricing error");
            }
        }
        return price;
    }

}
