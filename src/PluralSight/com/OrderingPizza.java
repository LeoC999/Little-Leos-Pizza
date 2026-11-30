package PluralSight.com;

import java.io.FileNotFoundException;

import java.util.Scanner;

public class OrderingPizza {
    public static void orders(Scanner itsPizzaTime) throws FileNotFoundException, InterruptedException {

        boolean running = true;
        while (running) {
            System.out.println("This is where the magic happens:");
            System.out.println("Press 1 if you'd like to order a pizza");
            System.out.println("Press 2 if you'd like to order a drink");
            System.out.println("Press 3 if you'd like to order  Garlic Knots");
            System.out.println("Press 4 if you'd like to Check out and see your total");
            System.out.println("Press 5 if you'd like to cancel your order");
            String choice = itsPizzaTime.next();

            switch (choice) {
                case "1":
                    ThePizzas.pizzas(itsPizzaTime);
                    break;
                case "2":
                    Drinks.drinks(itsPizzaTime);
                    break;
                case "3":
                    GarlicKnots.garlicKnots();
                    break;
            }
        }

    }
}