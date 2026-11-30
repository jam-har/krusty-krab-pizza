package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots implements Product{

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = new BigDecimal("1.50");
        return price;
    }

    @Override
    public String getDescription() {
        return "Garlic Knots: $" + getPrice();
    }
}
