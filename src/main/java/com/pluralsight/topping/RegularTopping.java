package com.pluralsight.topping;

import java.math.BigDecimal;

public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name);
    }

    @Override
    public BigDecimal getPrice(int size) {
        return BigDecimal.ZERO;
    }
}


