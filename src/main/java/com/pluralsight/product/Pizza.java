package com.pluralsight.product;

import com.pluralsight.topping.Meat;
import com.pluralsight.topping.PremiumTopping;
import com.pluralsight.topping.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements Product {
    private List<Topping> toppings = new ArrayList<>();
    private String crust;
    private boolean stuffedCrust;
    private int size;

    public Pizza(List<Topping> toppings, String crust, boolean stuffedCrust, int size) {
        this.toppings = toppings;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.size = size;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    };

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }


/*
    public BigDecimal getPrice(int size) {
        BigDecimal price = null;
        switch (size) {
            case 1 -> price = new BigDecimal("8.50");
            case 2 -> price = new BigDecimal("12.00");
            case 3 -> price = new BigDecimal("16.50");
            default -> System.out.println("Pricing error");
        }
        BigDecimal toppingsPrice = toppings.stream().map(Topping::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
   */
/*     for (Topping topping : toppings) {
            if (topping instanceof PremiumTopping) {
                toppingsPrice = toppingsPrice.add(topping.getPrice)
            }
        }*//*

        //price = price.add(toppingsPrice);
        return price;
    }
*/

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;
        switch (size) {
            case 1 -> price = new BigDecimal("8.50");
            case 2 -> price = new BigDecimal("12.00");
            case 3 -> price = new BigDecimal("16.50");
            default -> System.out.println("Pricing error");
        }
        BigDecimal toppingsPrice = toppings.stream()
                .map(topping -> topping.getPrice(size))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        price = toppingsPrice.add(price);
        return price;
    }


    @Override
    public String getDescription() {
        String yesOrNo;
        if (stuffedCrust) {
            yesOrNo = "yes";
        } else {
            yesOrNo = "no";
        }
        StringBuilder sb = new StringBuilder(size + " Pizza: " + crust + "Stuffed crust: " + yesOrNo);
        for (Topping topping : toppings) {
            sb.append(topping.getDescription());
        }
        sb.append("$ ").append(getPrice());
        return  sb.toString();
    }
}
