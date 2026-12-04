package com.pluralsight.user;

import com.pluralsight.product.Pizza;
import com.pluralsight.product.Product;
import com.pluralsight.topping.Topping;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();



    public void addProduct (Product product) {
        products.add(product);
    }
    public BigDecimal getTotalCost () {
/*        BigDecimal totalCost = BigDecimal.ZERO;
        for (Product product : products) {
            totalCost = totalCost.add(product.getPrice());
        }
        products.stream().filter(product -> product) instanceof Pizza ? ((Pizza) products.stream().filter(product -> product)) : null;
        for (Product product : products) {
            totalCost = totalCost.add(product.getPrice())
        }
        int size =*/
        BigDecimal totalCost = products.stream().map(Product::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalCost;
    }

    public boolean isEmpty () {
        if (products.isEmpty()) {
            System.out.println("Your order is empty");
            return true;
        }else return false;
    }

    public void clearOrder() {
        products.clear();
    }


    public String getDescription() {
        StringBuilder sb = new StringBuilder("Order:\n");
            for (Product product : products) {
                sb.append(product.getDescription()).append("\n");
            }
    sb.append("\n Total: " + getTotalCost());
        return sb.toString();}

    public void saveReceipt () {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("Receipt.txt"));
            bufferedWriter.write("Your order details and confirmation \n");
            bufferedWriter.write(getDescription());
            bufferedWriter.write("Thank you spending money with us!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
