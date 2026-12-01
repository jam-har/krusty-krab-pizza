package com.pluralsight.user;

import com.pluralsight.topping.Topping;

import java.util.Scanner;

public class UserInterface {
    private Order order;
    private Scanner userChoice = new Scanner(System.in);

    public Order newOrder() {
        return null;
    }
    public void exit() {}
    public void addPizza() {}
    public void addDrink() {}
    public void addGarlicKnots() {}
    public void checkout() {}
    public void cancel() {}
    public String chooseCrust() {
        return "";
    }
    public boolean chooseStuffedCrust() {
        return false;
    }
    public String chooseToppingName() {
        return "";
    }
    public boolean chooseExtra() {
        return false;
    }
    public Topping chooseToppings() {
        return null;
    }
    public int chooseSize() {
        return 0;
    }
    public String chooseFlavor() {
        return "";
    }
}
