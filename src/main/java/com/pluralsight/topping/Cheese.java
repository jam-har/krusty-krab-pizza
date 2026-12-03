package com.pluralsight.topping;

import java.math.BigDecimal;

public class Cheese extends PremiumTopping {
    public Cheese(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public BigDecimal getPrice(int size, boolean isExtra) {
        BigDecimal price = null;
        switch (size) {
            case 8 -> price = new BigDecimal("0.75");
            case 12 -> price = new BigDecimal("1.50");
            case 16 -> price = new BigDecimal("2.25");
            default -> System.out.println("Pricing error");
        }
        if(isExtra) {
            switch (size) {
                case 8 -> price = price.add(new BigDecimal("0.30"));
                case 12 -> price = price.add(new BigDecimal("0.60"));
                case 16 -> price = price.add(new BigDecimal("0.90"));
                default -> System.out.println("Pricing error");
            }
        }
        return price;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
