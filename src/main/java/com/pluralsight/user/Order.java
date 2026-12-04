package com.pluralsight.user;

import com.pluralsight.product.Drink;
import com.pluralsight.product.GarlicKnots;
import com.pluralsight.product.Pizza;
import com.pluralsight.product.Product;
import com.pluralsight.topping.Topping;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class Order {
    private List<Product> products = new ArrayList<>();


    public void addProduct(Product product) {
        products.add(product);
    }

    public BigDecimal getTotalCost() {

        BigDecimal totalCost = products.stream().map(Product::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalCost;
    }

    public boolean isEmpty() {
        if (products.isEmpty()) {
            System.out.println("Your order is empty. Please add at least one drink and order of garlic knots.");
            return true;
        } else if (!(products instanceof Pizza) && products instanceof Drink && products instanceof GarlicKnots) {return false;
        } else if (products instanceof Pizza) {
            return false;
        } else {
            System.out.println("Your order is empty. Please add at least one drink and order of garlic knots.");
            return false;
        }
    }

    public void clearOrder() {
        products.clear();
    }


    public String getDescription() {
        StringBuilder sb = new StringBuilder("Order:\n");
        for (Product product : products) {
            sb.append(product.getDescription()).append("\n");
        }
        sb.append("\nTotal: $").append(getTotalCost()).append("Thank you for your money!");
        return sb.toString();
    }

    public void saveReceipt() {
        try {
            LocalDateTime now = LocalDateTime.now();
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("Receipt.txt"));
            bufferedWriter.write("Your order details and confirmation \n");
            bufferedWriter.write("Time" + now);
            bufferedWriter.write(getDescription());
            bufferedWriter.write("Thank you spending money with us!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
