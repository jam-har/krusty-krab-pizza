package com.pluralsight.user;

import com.pluralsight.product.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();

    public void addProduct (Product product) {
        products.add(product);
    }
    public BigDecimal getTotalCost () {
        return null;
    }

    public boolean isEmpty () {
        return true;
    }

    public void saveReceipt () {}
}
