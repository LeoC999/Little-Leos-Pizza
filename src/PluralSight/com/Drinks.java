package PluralSight.com;

import java.util.Scanner;

public class Drinks {

    private String size;

    public Drinks(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public double getPrice() {

        switch (size) {

            case "Small":
                return 2.00;

            case "Medium":
                return 2.50;

            case "Large":
                return 3.00;

            default:
                return 0.0;
        }
    }


    public static Drinks drinks(Scanner scanner) {

        System.out.println("Choose a drink size:");
        System.out.println("Small");
        System.out.println("Medium");
        System.out.println("Large");

        String size = scanner.nextLine();

        Drinks drink = new Drinks(size);

        System.out.println(
                "Drink Price: $" +
                        drink.getPrice());

        return drink;
    }
}

