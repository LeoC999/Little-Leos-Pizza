package PluralSight.com;

public class PizzaTopings {

    private String name;
    private ToppingCategory category;
    private boolean extra;

    public PizzaTopings(String name,
                        ToppingCategory category,
                        boolean extra) {

        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public ToppingCategory getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }
}

