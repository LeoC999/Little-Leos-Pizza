package PluralSight.com;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BigReceipts {

    public static void saveReceipt(OrderingPizza order)
            throws IOException {

        BufferedWriter writer =
                new BufferedWriter(
                        new FileWriter("Receipts.txt"));

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "MM/dd/yyyy HH:mm:ss");

        writer.write(
                "========== RECEIPT ==========");
        writer.newLine();

        writer.write(
                "Date: " +
                        now.format(formatter));

        writer.newLine();
        writer.newLine();

        // Pizzas
        for (ThePizzas pizza : order.getPizzas()) {

            writer.write("PIZZA");
            writer.newLine();

            writer.write(
                    "Size: " +
                            pizza.getSize());
            writer.newLine();

            writer.write(
                    "Crust: " +
                            pizza.getCrust());
            writer.newLine();

            writer.write(
                    "Stuffed Crust: " +
                            pizza.getStuffedcrust());
            writer.newLine();

            writer.write("Toppings:");
            writer.newLine();

            for (PizzaTopings topping
                    : pizza.getPizzaTopings()) {

                if (topping.isExtra()) {
                    writer.write(
                            "- Extra " +
                                    topping.getName());
                }
                else {
                    writer.write(
                            "- " +
                                    topping.getName());
                }

                writer.newLine();
            }

            writer.write(
                    "Pizza Total: $" +
                            pizza.getPrice());

            writer.newLine();
            writer.newLine();
        }

        // Drinks
        for (Drinks drink : order.getDrinks()) {

            writer.write(
                    "Drink: $" +
                            drink.getPrice());

            writer.newLine();
        }

        // Garlic Knots
        for (GarlicKnots knots
                : order.getGarlicKnots()) {

            writer.write(
                    "Garlic Knots: $" +
                            knots.getPrice());

            writer.newLine();
        }

        writer.newLine();

        writer.write(
                "GRAND TOTAL: $" +
                        order.getPrice());

        writer.newLine();

        writer.write(
                "============================");

        writer.close();
    }

    public static void printReceipt()
            throws IOException {

        BufferedReader reader =
                new BufferedReader(
                        new FileReader("Receipts.txt"));

        String line;

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

        reader.close();
    }
}