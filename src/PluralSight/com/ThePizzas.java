package PluralSight.com;

import java.util.Scanner;

public class ThePizzas {

    private String size;
    private String crust;

    public ThePizzas(String size, String crust) {
        this.size = size;
        this.crust = crust;
    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }
    public double getPrice() {
        double price = 0.0;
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
        return price;
    }


    public static void pizzas(Scanner itsPizzaTime){
        boolean running = true;
        while(running){
            System.out.println("Welcome to Pizza time, select your size to get started");
            System.out.println("Our sizes are: \n8 inch \n12 inch \n16 inch");

            System.out.println("Enter your size:");
            String size = itsPizzaTime.next();
        }
    }
}
