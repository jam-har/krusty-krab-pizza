package com.pluralsight.user;

import com.pluralsight.topping.Topping;

import java.util.Locale;
import java.util.Scanner;

public class UserInterface {
    private Order order;
    private Scanner scanner = new Scanner(System.in);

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
        boolean stuffedCrust = false;
        System.out.println("Would you like stuffed crust (no additional charge)? Enter Y for yes or N for no");
        String userChoice = scanner.nextLine();
        while (true) {
            switch(userChoice.toLowerCase()) {
                case "y":System.out.println("Great choice, stuffed crust added!");
                    stuffedCrust = true;
                    break;
                case "n": System.out.println("Too much cheesy goodness for one night? Maybe next time.");
                    stuffedCrust = false;
                    break;
                default: System.out.println("Please enter Y or N");
            }
            return stuffedCrust;
        }
    }
    public String chooseToppingName() {
        System.out.println();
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
