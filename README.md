# Krusty Krab Pizza

<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## 
 A CLI application that allows user to customize and order pizza.

## Class Diagram

![Class Diagram](images/class-diagram.png)

## Features

- Shows menu to enter or order on home screen
- Shows order menu to add pizza, drinks, or garlic knots
- Prompts user for crust, size, and toppings options
- Lets user choose stuffed crust or extra topping
- Saves receipt of order

## User Stories

- As a user, I would like to order a pizza through the app, so that I can remotely choose the food I like without going in person
- As an admin I would like to ensure an order minimum, so that no empty orders are processed.
- As a user, I would like to personalize my pizza based on size, crust, sauce, and toppings, so that I may get a product as close to my personal preference as possible.
- As a user, I would like pricing adjusted for the size of my order, so I have an accurate depiction of what I am expected to pay.
- As a user, I would like to add extra meat and cheese, so that I can have more personalized portions.
- As a user, I would like a checkout screen with my order, so that I may confirm everything in my cart before proceeding.
- As a user, I would like a receipt, so that I may a record on file of my order details and payment.
- As a user, I would like to add side items, so that I can choose from more than pizza.
- As a user, I would like the option to return home from anywhere in the application, so that I can navigate between pages whenever desired.
- As a user, I would like to the option to cancel my order, so I can navigate the app and restart an order without deleting each item manually.
- As a user, I would like to be able to exit the application, so that I can leave when finished without crashing anything.


## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

- `kkp1.jpeg` sits at the project root, next to `pom.xml`. The program reads it at start.
- `Receipt.txt` is created by the program at the project root on the first run. -->

## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo
![Main menu](images/menu.png)

![Customize a pizza](images/pizza.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```    public List<Meat> chooseMeats() {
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


```
Although this still is not quite the end result, desired I am most proud of this because I had many questions about how I could implement an efficient way to display and choose options.
I really wanted to incorporate some of the newer or less-practiced concepts we learned and felt I was able to accomplish that to an extent.

## Future Work

- Increase functionality similar to a real site/app with options to add more of the same product without renavigating.
- Improve visuals with color and maybe interactive dropdown lists or buttons
- Create generic method for adding toppings to pizza
- Have better fail safes for when a user enters an invalid choice

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Microsoft Copilot for help with debugging
- Java Focus Student Workbooks
- _Java A Beginner's Guide Ninth Editon_ Herbert Schildt
- Stack Overflow <http://stackoverflow.com>

## Author

**Jamison Harris**

## Thanks

Thank you to Raymond Maroun, Walter Donnellan, Tony Zhang, Adrian Lewis, Maalik McCutchen, and Zion Freeman for assisting me with my code and providing emotional support and encouragement.  