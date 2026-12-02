package com.pluralsight.user;

import com.pluralsight.product.*;
import com.pluralsight.topping.RegularTopping;
import com.pluralsight.topping.Topping;

import java.util.*;
import java.util.stream.Stream;

import static java.util.Locale.filter;

public class UserInterface {
    private Order order = newOrder();
    private Scanner scanner = new Scanner(System.in);

    public void homeScreen() {
        System.out.println("Big News! Kru$ty Krab Pizza is now available for online ordering (pickup only, delivery is still a work in progress)");
        System.out.println("Navigate our platform and spend your money by choosing an option below (numbers only)");
        while (true) {
            System.out.println("1. New Order \n 0.Exit (enter 0 at any time while navigating to leave");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice) {
                case 1 -> newOrder();
                case 0 -> exit();
                default -> System.out.println("Sorry that is not a valid entry. Please try again.");
            }
        }
    }


    public Order newOrder() {
        return null;
    }
    public void exit() {
        System.out.println("Thank you for shopping with us!");
        System.exit(0);
    }
    public void addPizza() {}
    public void addDrink() {
        String flavor = chooseFlavor();
        int size = chooseSize();
        Drink drink = new Drink(flavor, size);
        order.addProduct(drink);
    }
    public void addGarlicKnots() {
        System.out.println("One order of garlic knots added!");
        GarlicKnots garlicKnots = new GarlicKnots();
        order.addProduct(garlicKnots);
    }
    public void checkout() {}
    public void cancel() {}
    public String chooseCrust() {
        String crust = "";
        while(true) {
            System.out.println("Select a crust by entering the corresponding number");
            System.out.println("1. Thin \n 2. Regular \n 3. Thick \n 4. Cauliflower");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice){
                case 1 -> crust = "Thin";
                case 2 -> crust = "Regular";
                case 3 -> crust = "Thick";
                case 4 -> crust = "Cauliflower";
                default -> {
                    System.out.println("Please select a crust from the list");
                    continue;
                }
            }
         return crust;
        }
    }
    public boolean chooseStuffedCrust() {
        boolean stuffedCrust = false;
        while (true) {
            System.out.println("Would you like stuffed crust (no additional charge)? Enter Y for yes or N for no");
            String userChoice = scanner.nextLine().trim();
            switch(userChoice.toLowerCase()) {//can I use ternary
                case "y":System.out.println("Great choice, stuffed crust added!");
                    stuffedCrust = true;
                    break;
                case "n": System.out.println("Too much cheesy goodness for one night? Maybe next time.");
                    stuffedCrust = false;
                    break;
                default: System.out.println("Please enter Y or N");
                continue;
            }
            return stuffedCrust;
        }
    }
    public String chooseToppingName() {
        System.out.println();
        return "";
    }
    public boolean chooseExtra() {
        boolean isExtra = false;
        System.out.println("Extra?");
        while(true){
            System.out.println("Select Y for yes or N for no");
            String userChoice = scanner.nextLine().trim();
            switch (userChoice.toLowerCase()) {
                case "y" -> isExtra = true;
                case "n" -> isExtra = false;
                default -> {
                    System.out.println("Please enter a valid response.");
                    continue;
                }
            }
            return isExtra;
        }
    }

    public ArrayList<RegularTopping> chooseToppings() {// is there a way to make hashmap or list then using the numbers, iterate to move corresponding topping to selected choice
        System.out.println("Choose as many topping as you'd like from the list below. Use the corresponding numbers separated by commas");
        System.out.println("1. Onions \n 2. Mushrooms \n 3. Bell Peppers \n 4. Olives \n 5. Tomatoes \n 6. Spinach \n 7. Basil \n 8. Pineapple \n 9. [Imitation] Anchovies");
        HashMap<Integer, String> options = new HashMap<>();
        options.put(1, "Onions");
        options.put(2, "Mushrooms");
        options.put(3, "Bell Peppers");
        options.put(4, "Olives");
        options.put(5, "Tomatoes");
        options.put(6, "Spinach");
        options.put(7, "Basil");
        options.put(8, "Pineapple");
        options.put(9, "Anchovies");
        String userChoice = scanner.nextLine().trim();
        List<Integer> choices = List.of(Integer.parseInt(Arrays.toString(userChoice.split(","))));
        ArrayList<RegularTopping> toppings  = new ArrayList<>();
        for (Integer choice : choices) {
            if (options.containsKey(choice)){
                toppings.add(new RegularTopping(options.get(choice)));
            }
            return toppings;
        }

/*
        String userChoice = scanner.nextLine().trim();
        List<String> choices = List.of(userChoice.split(","));
        ArrayList<Topping> toppings  = Stream.of(choices).filter(choice -> choice != null).toList();
*/




        return null;
    }

    public int chooseSize() {
        int size = 0;
        while(true) {
            System.out.println("Choose your size: enter s for small(8\"), M for Medium(12\"), or L for Large(16\")");
            String userChoice = scanner.nextLine().trim();
            switch(userChoice.toLowerCase()) {
                case "s" -> size = 8;
                case "m" -> size = 12;
                case "l" -> size = 16;
                default -> {
                    System.out.println("Please enter a valid size");
                    continue;
                }
            }
            return size;
        }
    }

    public String chooseFlavor() {
        String flavor = "";
        System.out.println("Drinks \n 1. Cola \n 2. Lemonade \n 3. Iced Tea \n 4. Water ");
        while(true) {
            System.out.println("Select your drink by entering the corresponding number.");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice){
                case 1 -> flavor = "Cola";
                case 2 -> flavor = "Lemonade";
                case 3 -> flavor = "Iced Tea";
                case 4 -> flavor = "Water";
                default -> {
                    System.out.println("Please select a drink from the list");
                    continue;
                }
            }
            return flavor;
        }
    }
}
