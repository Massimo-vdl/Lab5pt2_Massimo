package lab5pt2_massimo;

import java.util.HashMap;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author 2369824
 */
public class Lab5pt2_Massimo extends Application{
    private final HashMap<String, Double> priceMap = new HashMap<>();
    private final Label subtotalLabel = new Label("Subtotal: $0.00");
    private final Label taxLabel = new Label("Tax (10%): $0.00");
    private final Label tipLabel = new Label("Tip: $0.00");
    private final Label totalLabel = new Label("Total: $0.00");
    private double subtotal = 0.0;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        initializePriceMap();


        stage.setTitle("Baegs Food");
        
        Label beverageLabel = new Label("Beverage");
        ComboBox<String> beverageBox = new ComboBox();
        beverageBox.getItems().addAll("Coffee", "Tea", "Soft Drink", 
                "Water", "Milk", "Juice");
        
        Label appetizerLabel = new Label("Beverage");
        ComboBox<String> appetizerBox = new ComboBox();
        appetizerBox.getItems().addAll("Soup", "Salad", "Spring Rolls", "Garlic Bread", 
                "Chips and Salsa");
        
        Label mainLabel = new Label("Beverage");
        ComboBox<String> mainBox = new ComboBox();
        mainBox.getItems().addAll("Steak", "Grilled Chicken", "Chicken Alfredo", "Turkey Club", 
                "Shrimp Scampi", "Pasta", "Fish and Chips");
        
        Label dessertLabel = new Label("Beverage");
        ComboBox<String> dessertBox = new ComboBox();
        dessertBox.getItems().addAll("Apple Pie", "Carrot Cake", "Mud Pie", "Pudding", 
                "Apple Crisp");
        VBox beverageVBox = new VBox(5, beverageLabel, beverageBox);
        VBox appetizerVBox = new VBox(5, appetizerLabel, appetizerBox);
        VBox mainVBox = new VBox(5, mainLabel, mainBox);
        VBox dessertVBox = new VBox(5, dessertLabel, dessertBox);
        
        Slider tipSlider = new Slider(0, 20, 0);
        tipSlider.setShowTickLabels(true);
        tipSlider.setShowTickMarks(true);
        tipSlider.setMajorTickUnit(5);
        tipSlider.setBlockIncrement(1);
        HBox menuHBox = new HBox(10, beverageBox, appetizerBox, mainBox, dessertBox);
        menuHBox.setAlignment(Pos.CENTER);
        
        VBox billBox = new VBox(10, subtotalLabel, taxLabel, tipLabel, totalLabel);
        billBox.setPadding(new Insets(10));
        billBox.setStyle("-fx-border-color: gray; -fx-border-width: 1;");
        billBox.setAlignment(Pos.CENTER_LEFT);
        
        beverageBox.setOnAction(e -> addItem(beverageBox.getValue()));
        appetizerBox.setOnAction(e -> addItem(appetizerBox.getValue()));
        mainBox.setOnAction(e -> addItem(mainBox.getValue()));
        dessertBox.setOnAction(e -> addItem(dessertBox.getValue()));


        Button clearButton = new Button("Clear Bill");
        clearButton.setOnAction(e -> {
            subtotal = 0;
            beverageBox.setValue(null);
            appetizerBox.setValue(null);
            mainBox.setValue(null);
            dessertBox.setValue(null);
            tipSlider.setValue(0);
            updateLabels(0);
        });


        Label tipPercentLabel = new Label("Tip: 0%");
        tipSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            tipPercentLabel.setText(String.format("Tip: %.0f%%", newVal.doubleValue()));
            updateLabels(newVal.doubleValue());
        });


        VBox root = new VBox(20,
                new Label("Select Menu Items:"),
                menuHBox,
                tipPercentLabel,
                tipSlider,
                billBox,
                clearButton
        );
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));


        Scene scene = new Scene(root, 440, 400);
        stage.setScene(scene);
        stage.show();


    }


    private void initializePriceMap() {
        priceMap.put("Coffee", 2.50);
        priceMap.put("Tea", 1.00);
        priceMap.put("Soft Drink", 1.75);
        priceMap.put("Water", 2.95);
        priceMap.put("Milk", 1.50);
        priceMap.put("Juice", 2.50);


        priceMap.put("Soup", 4.50);
        priceMap.put("Salad", 3.75);
        priceMap.put("Spring Rolls", 5.25);
        priceMap.put("Garlic Bread", 3.00);
        priceMap.put("Chips and Salsa", 6.95);


        priceMap.put("Steak", 15.0);
        priceMap.put("Grilled Chicken", 13.50);
        priceMap.put("Chicken Alfredo", 31.95);
        priceMap.put("Turkey Club", 11.90);
        priceMap.put("Shrimp Scampi", 18.99);
        priceMap.put("Pasta", 11.75);
        priceMap.put("Fish and Chips", 12.25);
        
        priceMap.put("Apple Pie", 5.95);
        priceMap.put("Carrot Cake", 4.50);
        priceMap.put("Mub Pie", 4.75);
        priceMap.put("Pudding", 3.25);
        priceMap.put("Apple Crisp", 5.98);
    }


    private void addItem(String itemName) {
        if (itemName != null && priceMap.containsKey(itemName)) {
            subtotal += priceMap.get(itemName);
            updateLabels(0);
        }
    }


    private void updateLabels(double tipPercent) {
        double tax = subtotal * 0.10;
        double tip = subtotal * (tipPercent / 100);
        double total = subtotal + tax + tip;


        subtotalLabel.setText(String.format("Subtotal: $%.2f", subtotal));
        taxLabel.setText(String.format("Tax (10%%): $%.2f", tax));
        tipLabel.setText(String.format("Tip: $%.2f", tip));
        totalLabel.setText(String.format("Total: $%.2f", total));
    
    }
    
}
