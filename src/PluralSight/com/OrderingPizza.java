package PluralSight.com;

import java.io.FileNotFoundException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderingPizza {
    private List<ThePizzas> pizzas;
    private List<Drinks> drinks;
    private List<GarlicKnots> garlicKnots;

    public OrderingPizza(List<ThePizzas> pizzas, List<Drinks> drinks, List<GarlicKnots> garlicKnots) {
        this.pizzas = pizzas;
        this.drinks = drinks;
        this.garlicKnots = garlicKnots;
    }

    public void addPizzas(ThePizzas pizza) {
        this.pizzas.add(pizza);
    }

    public void addDrinks(Drinks drink) {
        this.drinks.add(drink);
    }

    public void addGarlicKnots(GarlicKnots garlicKnots) {
        this.garlicKnots.add(garlicKnots);
    }

    public List<ThePizzas> getPizzas() {
        return pizzas;
    }

    public List<Drinks> getDrinks() {
        return drinks;
    }

    public List<GarlicKnots> getGarlicKnots() {
        return garlicKnots;
    }
    public OrderingPizza() {

        pizzas = new ArrayList<>();
        drinks = new ArrayList<>();
        garlicKnots = new ArrayList<>();
    }

    public double getPrice() {

        double total = 0;

        for (ThePizzas pizza : pizzas) {
            total += pizza.getPrice();
        }

        for (Drinks drink : drinks) {
            total += drink.getPrice();
        }

        for (GarlicKnots knots : garlicKnots) {
            total += knots.getPrice();
        }

        return total;
    }

    public void displayOrder() {

        System.out.println("\n----- ORDER SUMMARY -----");

        for (ThePizzas pizza : pizzas) {
            System.out.println(
                    pizza.getSize() +
                            " pizza - $" +
                            pizza.getPrice());
        }

        for (Drinks drink : drinks) {
            System.out.println(
                    "Drink - $" +
                            drink.getPrice());
        }

        for (GarlicKnots knots : garlicKnots) {
            System.out.println(
                    "Garlic Knots - $" +
                            knots.getPrice());
        }

        System.out.println("-------------------------");
        System.out.println("Total: $" + getPrice());
    }


    public static void orders(Scanner itsPizzaTime) throws IOException, InterruptedException {

        OrderingPizza order = new OrderingPizza();

        boolean running = true;
        while (running) {
            System.out.println("This is where the magic happens:");
            System.out.println("Press 1 if you'd like to order a pizza");
            System.out.println("Press 2 if you'd like to order a drink");
            System.out.println("Press 3 if you'd like to order  Garlic Knots");
            System.out.println("Press 4 if you'd like to Check out and see your total");
            System.out.println("Press 5 if you'd like to cancel your order");

            String choice = itsPizzaTime.nextLine();

            switch (choice) {
                case "1":
                ThePizzas pizza =
                        ThePizzas.pizzas(itsPizzaTime);

                order.addPizzas(pizza);

                break;
                case "2":
                Drinks drink =
                        Drinks.drinks(itsPizzaTime);

                order.addDrinks(drink);

                break;

                case "3":

                    GarlicKnots knots =
                            GarlicKnots.garlicKnots();

                    order.addGarlicKnots(knots);

                    break;

                case "4":

                    order.displayOrder();

                    BigReceipts.saveReceipt(order);

                    System.out.println(
                            "Grand Total: $" +
                                    order.getPrice());

                    running = false;

                    break;

                case "5":

                    System.out.println("Order Cancelled.");

                    running = false;

                    break;

                default:

                    System.out.println("Please enter a valid option.");
            }
        }
    }
}




