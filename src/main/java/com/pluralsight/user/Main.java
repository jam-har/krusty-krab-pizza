package com.pluralsight.user;

import java.util.HashMap;
import java.util.Map;

public class Main {
/*    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface();
        System.out.println(userInterface.chooseStuffedCrust());
    }*/
public static void main(String[] args) {
/*    HashMap<Integer, String> options = new HashMap<>();
    options.put(1, "Onions");
    options.put(2, "Mushrooms");
    options.put(3, "Bell Peppers");
    options.put(4, "Olives");
    options.put(5, "Tomatoes");
    options.put(6, "Spinach");
    options.put(7, "Basil");
    options.put(8, "Pineapple");
    options.put(9, "Anchovies");
    System.out.println(options);

    StringBuilder sb = new StringBuilder("choose below: \n");
    for (Map.Entry<Integer, String> entry: options.entrySet()) {
        sb.append(String.format("%d %s%n", entry.getKey(), entry.getValue()));
    }
    System.out.println(sb);
}*/
    UserInterface userInterface = new UserInterface();
    userInterface.homeScreen();
}
}
