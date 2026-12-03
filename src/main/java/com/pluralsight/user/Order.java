package com.pluralsight.user;

import com.pluralsight.product.Pizza;
import com.pluralsight.product.Product;
import com.pluralsight.topping.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();



    public void addProduct (Product product) {
        products.add(product);
    }
    public BigDecimal getTotalCost () {
        BigDecimal totalCost = BigDecimal.ZERO;
        int size = 0;
        for (Product product : products) {
            totalCost = totalCost.add(product.getPrice(size));
        }
/*
        products.stream().filter(product -> product) instanceof Pizza ? ((Pizza) products.stream().filter(product -> product)) : null;
        for (Product product : products) {
            totalCost = totalCost.add(product.getPrice())
        }
        int size =
        BigDecimal totalCost = products.stream().map(Product::getPrice(size)).reduce(BigDecimal.ZERO, BigDecimal::add);
*/

        return totalCost;
    }

    public boolean isEmpty () {
        if (products.isEmpty()) {
            System.out.println("Your order is empty");
            return true;
        }else return false;
    }

    @Override
    public String toString() {
        return "Order:" +
                "products: " + products + "Total :$ " +
                getTotalCost();
    }

    public void saveReceipt () {}
}
