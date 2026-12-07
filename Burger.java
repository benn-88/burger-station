import java.util.ArrayList;
import java.util.List;

public class Burger {
    private String burgerName;
    private List<Ingredient> ingredients;

    public Burger(String burgerName) {
        this.burgerName = burgerName;
        this.ingredients = new ArrayList<>();
        this.ingredients.add(new Ingredient("Bun", 1.50, 140, true));
    }

    public String getBurgerName() {
        return burgerName;
    }

    public void setBurgerName(String burgerName) {
        this.burgerName = burgerName;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void addIngredient(Ingredient item) {
        if (item == null) {
            return;
        }
        for (int i = 0; i < ingredients.size(); i++) {
            if (ingredients.get(i).getName().equals(item.getName())) {
                return;
            }
        }
        ingredients.add(item);
    }

    public void removeIngredient(String itemName) {
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient item = ingredients.get(i);
            if (item.getName().equals(itemName) && !item.isRequired()) {
                ingredients.remove(i);
                return;
            }
        }
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (int i = 0; i < ingredients.size(); i++) {
            total += ingredients.get(i).getPrice();
        }
        return total;
    }

    public int getTotalCalories() {
        int total = 0;
        for (int i = 0; i < ingredients.size(); i++) {
            total += ingredients.get(i).getCalories();
        }
        return total;
    }

    public String getSummaryText() {
        return "Burger: " + burgerName;
    }
}