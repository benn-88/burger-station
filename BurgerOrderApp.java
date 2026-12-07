import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BurgerOrderApp extends Application {

    private CustomBurger currentBurger;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Burger Order Station");

        Label lblTitle = new Label("Burger Order Station");
        HBox topBox = new HBox(10);
        topBox.setPadding(new Insets(10));
        topBox.getChildren().add(lblTitle);

        GridPane formGrid = new GridPane();
        formGrid.setPadding(new Insets(10));
        formGrid.setHgap(10);
        formGrid.setVgap(10);

        ComboBox<String> cbBurger = new ComboBox<>();
        cbBurger.getItems().addAll("Beef Burger", "Chicken Burger", "Fish Burger");
        cbBurger.setValue("Beef Burger");

        Ingredient cheese = new Ingredient("Cheese", 1.20, 70, false);
        Ingredient lettuce = new Ingredient("Lettuce", 0.80, 10, false);
        Ingredient tomato = new Ingredient("Tomato", 0.70, 15, false);
        Ingredient bacon = new Ingredient("Bacon", 1.80, 95, false);

        CheckBox chkCheese = new CheckBox("Cheese ($1.20)");
        CheckBox chkLettuce = new CheckBox("Lettuce ($0.80)");
        CheckBox chkTomato = new CheckBox("Tomato ($0.70)");
        CheckBox chkBacon = new CheckBox("Bacon ($1.80)");

        VBox extrasBox = new VBox(6);
        extrasBox.getChildren().addAll(chkCheese, chkLettuce, chkTomato, chkBacon);

        TextField tfQty = new TextField("1");
        tfQty.setPrefWidth(60);

        Button btCalculate = new Button("Calculate");
        Button btReset = new Button("Reset");
        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(btCalculate, btReset);

        Label lblStatus = new Label("Ready");

        formGrid.add(new Label("Burger:"), 0, 0);
        formGrid.add(cbBurger, 1, 0);
        formGrid.add(new Label("Add-ons:"), 0, 1);
        formGrid.add(extrasBox, 1, 1);
        formGrid.add(new Label("Quantity (1-5):"), 0, 2);
        formGrid.add(tfQty, 1, 2);
        formGrid.add(buttonBox, 1, 3);
        formGrid.add(new Label("Status:"), 0, 4);
        formGrid.add(lblStatus, 1, 4);

        TextArea taOutput = new TextArea();
        taOutput.setEditable(false);
        taOutput.setPrefHeight(130);

        VBox bottomBox = new VBox(6);
        bottomBox.setPadding(new Insets(10));
        bottomBox.getChildren().addAll(new Label("Order Summary:"), taOutput);

        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setCenter(formGrid);
        root.setBottom(bottomBox);

        currentBurger = CustomBurger.createBurger("Beef Burger");

        btCalculate.setOnAction(e -> {
            int qty;
            try {
                qty = Integer.parseInt(tfQty.getText().trim());
                if (qty < 1 || qty > 5) {
                    lblStatus.setText("Enter 1 to 5 only.");
                    return;
                }
            } catch (Exception ex) {
                lblStatus.setText("Invalid quantity.");
                return;
            }

            currentBurger = CustomBurger.createBurger(cbBurger.getValue());
            if (chkCheese.isSelected()) {
                currentBurger.addIngredient(cheese);
            }
            if (chkLettuce.isSelected()) {
                currentBurger.addIngredient(lettuce);
            }
            if (chkTomato.isSelected()) {
                currentBurger.addIngredient(tomato);
            }
            if (chkBacon.isSelected()) {
                currentBurger.addIngredient(bacon);
            }

            taOutput.setText(buildOrderSummary(currentBurger, qty));
            lblStatus.setText("Order calculated.");
        });

        btReset.setOnAction(e -> {
            cbBurger.setValue("Beef Burger");
            chkCheese.setSelected(false);
            chkLettuce.setSelected(false);
            chkTomato.setSelected(false);
            chkBacon.setSelected(false);
            tfQty.setText("1");
            taOutput.setText("");
            currentBurger = CustomBurger.createBurger("Beef Burger");
            lblStatus.setText("Reset.");
        });

        Scene scene = new Scene(root, 460, 460);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private String buildOrderSummary(CustomBurger burger, int qty) {
        StringBuffer sb = new StringBuffer();
        sb.append(burger.getSummaryText()).append("\n");
        sb.append("Items:\n");
        for (int i = 0; i < burger.getIngredients().size(); i++) {
            Ingredient item = burger.getIngredients().get(i);
            sb.append("- ").append(item.getName())
              .append(" ($").append(item.getPrice())
              .append(", ").append(item.getCalories()).append(" kcal)\n");
        }
        sb.append("Quantity: ").append(qty).append("\n");
        sb.append("Total Price: $").append(burger.getTotalPrice() * qty).append("\n");
        sb.append("Total Calories: ").append(burger.getTotalCalories() * qty).append(" kcal");
        return sb.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}