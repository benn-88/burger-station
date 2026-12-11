public class CustomBurger extends Burger {

    public CustomBurger(String burgerType) {
        super(burgerType);
        if (burgerType.equals("Chicken Burger")) {
            getIngredients().add(new Ingredient("Chicken Patty", 4.00, 210, true));
        } else if (burgerType.equals("Fish Burger")) {
            getIngredients().add(new Ingredient("Fish Patty", 4.20, 220, true));
        } else {
            getIngredients().add(new Ingredient("Beef Patty", 4.50, 260, true));
        }
    }

    public static CustomBurger createBurger(String burgerType) {
        return new CustomBurger(burgerType);
    }

    @Override
    public String getSummaryText() {
        return "Custom Burger: " + getBurgerName();
    }
}
