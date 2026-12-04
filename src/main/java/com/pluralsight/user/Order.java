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


    public String getDescription() {
        StringBuilder sb = new StringBuilder("Order:\n");
            for (Product product : products) {
                sb.append(product.getDescription()).append("\n");
            }
    sb.append("\n Total: " + getTotalCost());
        return sb.toString();}

    public void saveReceipt () {}
}
