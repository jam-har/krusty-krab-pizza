package com.pluralsight;

import java.math.BigDecimal;

public interface Product {

    BigDecimal getPrice(int size);

    String getDescription();
}
