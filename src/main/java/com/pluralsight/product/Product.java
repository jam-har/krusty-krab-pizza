package com.pluralsight.product;

import java.math.BigDecimal;

public interface Product {

    //BigDecimal getPrice(int size);
    BigDecimal getPrice();

    String getDescription();
}
