package PluralSight.com;


import java.io.IOException;
import java.util.Scanner;

public class HomeScreen {
    public static void homeScreen (Scanner itspizzatime ) throws IOException, InterruptedException {
        boolean running = true;
        while (running) {

            System.out.println("-----------Home Screen------------");
            System.out.println("Welcome to Leo's Pizza! ");
            System.out.println("To help you get started press 0 to place an order.");
            System.out.println("If you wish to leave without placing an order press 1 to exit.");
            System.out.println("Input your number here: ");
            System.out.println("------------------------------------");

            String startingOrder = itspizzatime.nextLine();

            switch (startingOrder) {
                case "0":
                    OrderingPizza.orders(itspizzatime);
                    break;
                case "1":
                    running = false;
                    break;
            }

        }
    }
}
