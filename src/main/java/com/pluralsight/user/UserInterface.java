package com.pluralsight.user;

import com.pluralsight.product.*;
import com.pluralsight.topping.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.stream.Stream;

import static java.util.Locale.filter;

public class UserInterface {
    private Order order = new Order();
    private Scanner scanner = new Scanner(System.in);

    public void homeScreen() {
        BufferedImage original = null;
        try {
            original = ImageIO.read(new File("kkp1.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        int width = 80;
        int height = (int) (original.getHeight() * (width / (double) original.getWidth()) * 0.55);

        Image scaled = original.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        image.getGraphics().drawImage(scaled, 0, 0, null);

        // Characters from darkest to lightest
        String chars = "@%#*+=-:. ";

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color pixel = new Color(image.getRGB(x, y));
                double brightness = (0.299 * pixel.getRed() + 0.587 * pixel.getGreen() + 0.114 * pixel.getBlue()) / 255.0;
                int index = (int) (brightness * (chars.length() - 1));
                System.out.print(chars.charAt(index));
            }
            System.out.println();
        }


        System.out.println("Big News! Kru$ty Krab Pizza is now available for online ordering (pickup only, delivery is still a work in progress)");
        System.out.println("Navigate our platform and spend your money by choosing an option below (numbers only)");
        while (true) {
            System.out.println("1. New Order \n0. Exit");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice) {
                case 1 -> newOrder();
                case 0 -> exit();
                default -> {
                    System.out.println("Sorry that is not a valid entry. Please try again.");
                    continue;
                }
            }
        }
    }


    public Order newOrder() {
        while (true) {
            System.out.println("Start a new order\n" +
                    "1. Add Pizza\n" +
                    "2. Add drink\n" +
                    "3. Add Garlic Knots\n" +
                    "4. Checkout\n" +
                    "0. Cancel Order\n");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice) {
                case 1 -> addPizza();
                case 2 -> addDrink();
                case 3 -> addGarlicKnots();
                case 4 -> {
                    checkout();
                    return order;
                }
                case 5 -> cancel();
            }
        }
    }

    public void exit() {
        System.out.println("Thank you for shopping with us!");
        System.exit(0);
    }

    public void addPizza() {
        List<Topping> toppings = new ArrayList<>();
        String crust = chooseCrust();
        System.out.println("Sizes: Small(8\") Medium(12\") Large(16\") ");
        int size = chooseSize();
        boolean stuffedCrust = false;
        Pizza pizza = new Pizza(toppings, crust, stuffedCrust, size);
        List<Meat> meats = chooseMeats();
        List<Cheese> cheeses = chooseCheeses();
        List<RegularTopping> regularToppings = chooseRegularToppings();
        List<Sauce> sauces = chooseSauces();
        toppings = Stream.of(meats, cheeses, regularToppings, sauces).flatMap(List::stream).map(topping -> (Topping) topping).toList();
        toppings.forEach(pizza::addTopping);//see if i can add above
        pizza.setStuffedCrust(chooseStuffedCrust());
        order.addProduct(pizza);


    }

    public void addDrink() {
        String flavor = chooseFlavor();
        int size = chooseSize();
        System.out.println("Drink added!");
        Drink drink = new Drink(flavor, size);
        order.addProduct(drink);
    }

    public String chooseFlavor() {
        String flavor = "";
        System.out.println("Drinks \n 1. Cola \n 2. Lemonade \n 3. Iced Tea \n 4. Water \n 5. Diet Dr. Kelp");
        while (true) {
            System.out.println("Select your drink by entering the corresponding number.");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice) {
                case 1 -> flavor = "Cola";
                case 2 -> flavor = "Lemonade";
                case 3 -> flavor = "Iced Tea";
                case 4 -> flavor = "Water";
                case 5 -> flavor = "Diet Dr. Kelp";
                default -> {
                    System.out.println("Please select a drink from the list");
                    continue;
                }
            }
            return flavor;
        }
    }

    public void addGarlicKnots() {
        System.out.println("One order of garlic knots added!");
        GarlicKnots garlicKnots = new GarlicKnots();
        order.addProduct(garlicKnots);
    }

    public void checkout() {
        while (true) {
            System.out.println(order.getDescription());
            System.out.println(" Press 1 to confirm or 0 to cancel");
            String userChoice = scanner.nextLine().trim();
            if (userChoice.equalsIgnoreCase("1")) {
                if (!order.isEmpty()) {
                    System.out.println(order.getDescription());
                    order.saveReceipt();
                    order.clearOrder();
                    return;
                } else continue;
            } else if (userChoice.equalsIgnoreCase("0")) {
                cancel();
            } else {
                System.out.println("Enter a valid option");
                continue;
            }
        }
    }

    public void cancel() {
        order.clearOrder();
        System.out.println("Order cleared");
        homeScreen();
    }

    public int chooseSize() {
        int size = 0;
        while (true) {
            System.out.println("Choose your size: enter S for Small, M for Medium, or L for Large");
            String userChoice = scanner.nextLine().trim();
            switch (userChoice.toLowerCase()) {
                case "s" -> size = 1;
                case "m" -> size = 2;
                case "l" -> size = 3;
                default -> {
                    System.out.println("Please enter a valid size");
                    continue;
                }
            }
            return size;
        }
    }

    public String chooseCrust() {
        String crust = "";
        while (true) {
            System.out.println("Select a crust by entering the corresponding number");
            System.out.println("1. Thin \n 2. Regular \n 3. Thick \n 4. Cauliflower");
            int userChoice = scanner.nextInt();
            scanner.nextLine();
            switch (userChoice) {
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

    public List<Meat> chooseMeats() {
        while (true) {
            HashMap<Integer, String> options = new HashMap<>();
            options.put(1, "Pepperoni");
            options.put(2, "Sausage");
            options.put(3, "Ham");
            options.put(4, "Bacon");
            options.put(5, "Chicken");
            options.put(6, "Meatball");
            StringBuilder sb = new StringBuilder("Choose as many meat options as you'd like from the list below. Use the corresponding numbers with spaces in between\n");
            for (Map.Entry<Integer, String> entry : options.entrySet()) {
                sb.append(String.format("%d %s%n", entry.getKey(), entry.getValue()));
            }
            System.out.println(sb);
            String userChoice = scanner.nextLine().trim();
            List<Integer> choices = Arrays.stream(userChoice.split(" ")).map(String::trim).map(Integer::parseInt).toList();//List.of(Integer.parseInt(Arrays.toString(userChoice.split(" "))));
            ArrayList<Meat> meats = new ArrayList<>();
            for (Integer choice : choices) {
                if (options.containsKey(choice)) {
                    System.out.println(options.get(choice) + ": ");
                    boolean isExtra = chooseExtra();
                    meats.add(new Meat(options.get(choice), isExtra));
                } else {
                    System.out.println("Please enter a valid choice or enter to skip");
                    break;
                }
            }
            return meats;
        }
    }

    public List<Cheese> chooseCheeses() {
        HashMap<Integer, String> options = new HashMap<>();
        options.put(1, "Mozzarella");
        options.put(2, "Parmesan");
        options.put(3, "Ricotta");
        options.put(4, "Goat Cheese");
        options.put(5, "Feta");
        StringBuilder sb = new StringBuilder("Choose as many meat options as you'd like from the list below. Use the corresponding numbers with spaces in between\n");
        for (Map.Entry<Integer, String> entry : options.entrySet()) {
            sb.append(String.format("%d %s%n", entry.getKey(), entry.getValue()));
        }
        System.out.println(sb);
        String userChoice = scanner.nextLine().trim();
        List<Integer> choices = Arrays.stream(userChoice.split(" ")).map(String::trim).map(Integer::parseInt).toList();//List.of(Integer.parseInt(Arrays.toString(userChoice.split(" "))));
        ArrayList<Cheese> cheeses = new ArrayList<>();
        for (Integer choice : choices) {
            if (options.containsKey(choice)) {
                System.out.println(options.get(choice) + ": ");
                boolean isExtra = chooseExtra();
                cheeses.add(new Cheese(options.get(choice), isExtra));
            } else {
                System.out.println("Please enter a valid choice or enter to skip");
                break;
            }
        }
        return cheeses;
    }

    public boolean chooseExtra() {
        boolean isExtra = false;
        System.out.println("Would you like extra?");
        while (true) {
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


    public List<RegularTopping> chooseRegularToppings() {// is there a way to make hashmap or list then using the numbers, iterate to move corresponding topping to selected choice
        while (true) {
            HashMap<Integer, String> options = new HashMap<>();
            options.put(1, "Onions");
            options.put(2, "Mushrooms");
            options.put(3, "Bell Peppers");
            options.put(4, "Olives");
            options.put(5, "Tomatoes");
            options.put(6, "Spinach");
            options.put(7, "Basil");
            options.put(8, "Pineapple");
            options.put(9, "[Imitation] Anchovies");
            StringBuilder sb = new StringBuilder("Choose as many toppings as you'd like from the list below. Use the corresponding numbers with spaces in between\n");
            for (Map.Entry<Integer, String> entry : options.entrySet()) {
                sb.append(String.format("%d %s%n", entry.getKey(), entry.getValue()));
            }
            System.out.println(sb);
            String userChoice = scanner.nextLine().trim();
            List<Integer> choices = Arrays.stream(userChoice.split(" ")).map(String::trim).map(Integer::parseInt).toList();//List.of(Integer.parseInt(Arrays.toString(userChoice.split(" "))));
            ArrayList<RegularTopping> toppings = new ArrayList<>();
            for (Integer choice : choices) {
                if (options.containsKey(choice)) {
                    toppings.add(new RegularTopping(options.get(choice)));
                } else {
                    System.out.println("Please enter a valid choice or enter to skip");
                    break;
                }
            }
            return toppings;
        }
    }

    public List<Sauce> chooseSauces() {// is there a way to make hashmap or list then using the numbers, iterate to move corresponding topping to selected choice
        while (true) {
            HashMap<Integer, String> options = new HashMap<>();
            options.put(1, "Marinara");
            options.put(2, "Alfredo");
            options.put(3, "Pesto");
            options.put(4, "BBQ");
            options.put(5, "Buffalo");
            options.put(6, "Olive Oil");
            StringBuilder sb = new StringBuilder("Choose as many sauces as you'd like from the list below. Use the corresponding numbers with space in between\n");
            for (Map.Entry<Integer, String> entry : options.entrySet()) {
                sb.append(String.format("%d %s%n", entry.getKey(), entry.getValue()));
            }
            System.out.println(sb);
            String userChoice = scanner.nextLine().trim();
            List<Integer> choices = Arrays.stream(userChoice.split(" ")).map(String::trim).map(Integer::parseInt).toList();//List.of(Integer.parseInt(Arrays.toString(userChoice.split(" "))));
            ArrayList<Sauce> sauces = new ArrayList<>();
            for (Integer choice : choices) {
                if (options.containsKey(choice)) {
                    sauces.add(new Sauce(options.get(choice)));
                } else {
                    System.out.println("Please enter a valid choice or enter to skip");
                    break;
                }
            }
            return sauces;
        }
    }

    public boolean chooseStuffedCrust() {
        boolean stuffedCrust = false;
        while (true) {
            System.out.println("Would you like stuffed crust (no additional charge)? Enter Y for yes or N for no");
            String userChoice = scanner.nextLine().trim();
            switch (userChoice.toLowerCase()) {//can I use ternary
                case "y":
                    System.out.println("Great choice, stuffed crust added!");
                    stuffedCrust = true;
                    break;
                case "n":
                    System.out.println("Too much cheesy goodness for one night? Maybe next time.");
                    stuffedCrust = false;
                    break;
                default:
                    System.out.println("Please enter Y or N");
                    continue;
            }
            return stuffedCrust;
        }
    }


}
