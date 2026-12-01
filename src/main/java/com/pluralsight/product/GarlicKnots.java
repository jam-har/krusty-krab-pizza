package com.pluralsight.product;

import java.math.BigDecimal;

public class GarlicKnots implements Product {

    @Override
    public BigDecimal getPrice(int size) {
        BigDecimal price = new BigDecimal("1.50");
        return price;
    }

    public String getDescription() {
        return "Garlic Knots: $" + getPrice(0);
    }
}