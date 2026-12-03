package PluralSight.com;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ThePizzas {

    private String size;
    private String crust;
    private boolean stuffedcrust;
    private List<PizzaTopings> pizzaTopings;

    public ThePizzas(String size, String crust, boolean stuffedcrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedcrust = stuffedcrust;
        this.pizzaTopings = new ArrayList<>();
    }

    public List<PizzaTopings> getPizzaTopings() {
        return pizzaTopings;
    }

    public boolean getStuffedcrust() {
        return stuffedcrust;
    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public void addTopping(PizzaTopings topping) {
        pizzaTopings.add(topping);
    }

    public double getPrice() {
        double price = 0.0;
        // Base pizza price
        switch (size) {
            case "8 inch":
                price = 8.50;
                break;

            case "12 inch":
                price = 12.00;
                break;

            case "16 inch":
                price = 16.50;
                break;
        }

        // Stuffed crust charge
        if (stuffedcrust) {
            price += 2.00;
        }

        for (PizzaTopings topping : pizzaTopings) {

            switch (topping.getCategory()) {
                case MEAT:
                    if (size.equals("8 inch")) {
                        price += 1.00;

                        if (topping.isExtra()) {
                            price += .50;
                        }
                    } else if (size.equals("12 inch")) {
                        price += 2.00;

                        if (topping.isExtra()) {
                            price += 1.00;
                        }
                    } else if (size.equals("16 inch")) {
                        price += 3.00;

                        if (topping.isExtra()) {
                            price += 1.50;
                        }
                    }

                    break;

                case CHEESE:
                    if (size.equals("8 inch")) {
                        price += .75;

                        if (topping.isExtra()) {
                            price += .30;
                        }
                    } else if (size.equals("12 inch")) {
                        price += 1.50;

                        if (topping.isExtra()) {
                            price += .60;
                        }
                    } else if (size.equals("16 inch")) {
                        price += 2.25;

                        if (topping.isExtra()) {
                            price += .90;
                        }
                    }
                    break;

                case REGULAR:
                case SAUCE:
                    price += 0;
                    break;
            }

        }
        return price;
    }

    public static  ThePizzas pizzas(Scanner itsPizzaTime) {

            //size choices

            System.out.println("Welcome to Pizza time, select your size to get started");
            System.out.println("Our sizes are: \n8 inch \n12 inch \n16 inch");
            System.out.println("Enter your desired size:");
            String size = itsPizzaTime.nextLine();

            //crust choices

            System.out.println("Here are our crust options:");
            System.out.println("Here are our options: \nThin \nRegular \nThick \nCauliflower");
            System.out.println("Enter your desired crust:");
            String crust = itsPizzaTime.nextLine();

            //Extra stuffed crust

            System.out.println("Would you like Stuffed crust? Yes or No?");
            System.out.println("Enter yes or no here:");
            boolean stuffedcrust = itsPizzaTime.nextLine().equalsIgnoreCase("Yes");

            //Making the pizza order in reality

            ThePizzas pizza = new ThePizzas(size, crust, stuffedcrust);

            //Meat
            System.out.println("Chose a meat topping \nPepporoni \nHam \nSasuage \nBacon \nChicken \nMeatball");
            System.out.println("Enter your desired meat:");
            String meat = itsPizzaTime.nextLine();
            System.out.println("Extra " + meat + "? (yes/no)");

            boolean extraMeat =
                    itsPizzaTime.nextLine().equalsIgnoreCase("yes");

            pizza.addTopping(
                    new PizzaTopings(meat, ToppingCategory.MEAT, extraMeat));
            // Cheese
            System.out.println(
                    "Choose a cheese:\n" +
                            "Mozzarella\n" +
                            "Parmesan\n" +
                            "Ricotta\n" +
                            "Goat Cheese\n" +
                            "Feta");

            String cheese = itsPizzaTime.nextLine();

            System.out.println("Extra cheese? (yes/no)");

            boolean extraCheese =
                    itsPizzaTime.nextLine().equalsIgnoreCase("yes");

            pizza.addTopping(
                    new PizzaTopings(
                            cheese,
                            ToppingCategory.CHEESE,
                            extraCheese));

            // Sauce
            System.out.println(
                    "Choose a sauce:\n" +
                            "Marinara\n" +
                            "Alfredo\n" +
                            "Pesto\n" +
                            "BBQ\n" +
                            "Buffalo\n" +
                            "Olive Oil");

            String sauce = itsPizzaTime.nextLine();

            pizza.addTopping(
                    new PizzaTopings(
                            sauce,
                            ToppingCategory.SAUCE,
                            false));

            // Regular Topping
            System.out.println(
                    "Choose a regular topping:\n" +
                            "Onions\n" +
                            "Mushrooms\n" +
                            "Bell Peppers\n" +
                            "Olives\n" +
                            "Tomatoes\n" +
                            "Spinach\n" +
                            "Basil\n" +
                            "Pineapple\n" +
                            "Anchovies");

            String regular = itsPizzaTime.nextLine();

            pizza.addTopping(
                    new PizzaTopings(
                            regular,
                            ToppingCategory.REGULAR,
                            false));

            // Receipt Preview
            System.out.println("Pizza Size: " + pizza.getSize());
            System.out.println("Crust: " + pizza.getCrust());
            System.out.println("Stuffed Crust: " + pizza.getStuffedcrust());
            System.out.println("Total Price: $" + pizza.getPrice());
            System.out.println("Toppings:");

            for (PizzaTopings topping : pizza.getPizzaTopings()) {

                if (topping.isExtra()) {
                    System.out.println("Extra " + topping.getName());
                } else {
                    System.out.println(topping.getName());
                }
            }
        return pizza;
        }
        
    }



