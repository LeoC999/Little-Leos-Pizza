package PluralSight.com;

import java.io.FileNotFoundException;

public class GarlicKnots {


    public double getPrice() {
        return 1.50;
    }
    public static GarlicKnots garlicKnots() {

        GarlicKnots knots = new GarlicKnots();

        System.out.println("Garlic Knots added.");
        System.out.println(
                "Price: $" +
                        knots.getPrice());

        return knots;
    }

}



