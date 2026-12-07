public class Ingredient {
    private String name;
    private double price;
    private int calories;
    private boolean required;

    public Ingredient(String name, double price, int calories, boolean required) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.required = required;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }
}