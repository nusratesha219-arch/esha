class Drinks {

    private String name;
    private String[] ingredients;
    private double price;
    private float calories;
    private String type;
    private int sizeInLitter;

    public Drinks() {}

    public Drinks(String name, String[] ingredients, double price, float calories, String type, int sizeInLitter) {
        this.name = name;
        this.ingredients = ingredients;
        this.price = price;
        this.calories = calories;
        this.type = type;
        this.sizeInLitter = sizeInLitter;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setSize(int sizeInLitter) {
        this.sizeInLitter = sizeInLitter;
    }

    public String getType() {
        return type;
    }

    public int getSize() {
        return sizeInLitter;
    }

    public void removeIngredient(String ingredient) {
        for (int i = 0; i < ingredients.length; i++) {
            if (ingredients[i] != null && ingredients[i].equals(ingredient)) {
                ingredients[i] = null;
                break;
            }
        }
    }

    public void addIngredient(String ingredient) {
        String[] newIngredients = new String[ingredients.length + 1];
        System.arraycopy(ingredients, 0, newIngredients, 0, ingredients.length);
        newIngredients[ingredients.length] = ingredient;
        ingredients = newIngredients;
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Ingredients:");
        for (String ingredient : ingredients) {
            if (ingredient != null) {
                System.out.println("- " + ingredient);
            }
        }
        System.out.println("Price: " + price);
        System.out.println("Calories: " + calories);
        System.out.println("Type: " + type);
        System.out.println("Size in Liters: " + sizeInLitter);
    }
}

class Burger {

    private String name;
    private String[] ingredients;
    private double price;
    private float calories;
    private int numberOfPatty;

    static String addOn = "...";

    public Burger() {}

    public Burger(String name, String[] ingredients, double price, float calories, int numberOfPatty) {
        this.name = name;
        this.ingredients = ingredients;
        this.price = price;
        this.calories = calories;
        this.numberOfPatty = numberOfPatty;
    }

    public void setNumberOfPatty(int numberOfPatty) {
        this.numberOfPatty = numberOfPatty;
    }

    public int getNumberOfPatty() {
        return numberOfPatty;
    }

    public void removeIngredient(String ingredient) {
        for (int i = 0; i < ingredients.length; i++) {
            if (ingredients[i] != null && ingredients[i].equals(ingredient)) {
                ingredients[i] = null;
                break;
            }
        }
    }

    public void addIngredient(String ingredient) {
        String[] newIngredients = new String[ingredients.length + 1];
        System.arraycopy(ingredients, 0, newIngredients, 0, ingredients.length);
        newIngredients[ingredients.length] = ingredient;
        ingredients = newIngredients;
    }

    public static void showDetails() {
        System.out.println("Burger Details:");
        System.out.println("Add On: " + addOn);
    }
}

class Pizza {

    private String name;
    private String[] ingredients;
    private double price;
    private float calories;
    private int sizeInInches;

    public Pizza() {}

    public Pizza(String name, String[] ingredients, double price, float calories, int sizeInInches) {
        this.name = name;
        this.ingredients = ingredients;
        this.price = price;
        this.calories = calories;
        this.sizeInInches = sizeInInches;
    }

    public void setSize(int sizeInInches) {
        this.sizeInInches = sizeInInches;
    }

    public int getSize() {
        return sizeInInches;
    }

    public void removeIngredient(String ingredient) {
        for (int i = 0; i < ingredients.length; i++) {
            if (ingredients[i] != null && ingredients[i].equals(ingredient)) {
                ingredients[i] = null;
                break;
            }
        }
    }

    public void addIngredient(String ingredient) {
        String[] newIngredients = new String[ingredients.length + 1];
        System.arraycopy(ingredients, 0, newIngredients, 0, ingredients.length);
        newIngredients[ingredients.length] = ingredient;
        ingredients = newIngredients;
    }

    public static void showDetails() {
        System.out.println("Pizza Details:");
        // Add any specific details for Pizza here, if needed.
    }
}

public class Start {

    public static void main(String[] args) {
        // Create objects
        Drinks drinks1 = new Drinks("Cola", new String[]{"Water", "Sugar", "Caramel", "Caffeine"}, 1.50, 150.0, "Cold", 0.5);
        Drinks drinks2 = new Drinks("Orange Juice", new String[]{"Orange", "Sugar"}, 2.00, 120.0, "Cold", 0.4);

        Burger burger = new Burger("Classic Burger", new String[]{"Bun", "Beef Patty", "Lettuce", "Tomato", "Onion"}, 5.99, 550.0, 1);
        burger.setNumberOfPatty(2);
        Burger.showDetails(); // Calling static method

        Pizza pizza = new Pizza("Margherita", new String[]{"Dough", "Tomato Sauce", "Mozzarella Cheese", "Basil"}, 8.99, 800.0, 12);
        pizza.setSize(14);

        // Demonstrate methods
        drinks1.showDetails();
        drinks2.showDetails();

        burger.showDetails();
        System.out.println("Number of Patty: " + burger.getNumberOfPatty());

        pizza.showDetails();
        System.out.println("Size in Inches: " + pizza.getSize());
    }
}
