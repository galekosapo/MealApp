package gr.unipi.MealLabApp;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import model.themealdb.Meal;
import services.MealApiService;
import exception.MealApiAppException;

/*
Η κλάση MealDetailsWindow είναι υπεύθυνη για την εμφάνιση όλων των λεπτομερειών μιας συνταγής σε ξεχωριστό παράθυρο.
Η εφαρμογή περνάει ένα αντικείμενο Meal που συνήθως περιέχει μόνο βασικά στοιχεία (id, name, thumbnail). Για να εμφανιστούν
όλες οι πληροφορίες, το παράθυρο καλεί το API και φορτώνει το πλήρες Meal με όλες τις λεπτομέρειες.
 
Το UI περιλαμβάνει: εικόνα συνταγής, όνομα, κατηγορία, περιοχή, οδηγίες παρασκευής,
λίστα υλικών και δοσολογιών (1–20) ,κουμπιά για Favorites και Cooked
 */


public class MealDetailsWindow {

    private final Meal meal;

    //constructor 
    public MealDetailsWindow(Meal meal) {
        this.meal = meal;
    }

    public void start(Stage stage) {
        stage.setTitle("Meal Details");

        VBox root = new VBox(15);
        root.setPadding(new Insets(15));

        try {
            //  Φόρτωση πλήρων δεδομένων από API
            MealApiService api = new MealApiService();
            Meal fullMeal = api.getMealDetails(meal.getIdMeal());

            //εικόναα συνταγής
            ImageView imageView = new ImageView(new Image(fullMeal.getStrMealThumb()));
            imageView.setFitWidth(300);
            imageView.setPreserveRatio(true);

            // βασικές πληροφορίες
            Label name = new Label("Name: " + fullMeal.getStrMeal());
            name.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

            Label category = new Label("Category: " + fullMeal.getStrCategory());
            Label area = new Label("Area: " + fullMeal.getStrArea());

            Label instructions = new Label("Instructions:\n" + fullMeal.getStrInstructions());
            instructions.setWrapText(true);

            VBox ingredientsBox = new VBox(5);
            ingredientsBox.getChildren().add(new Label("Ingredients:"));

            for (int i = 1; i <= 20; i++) {
                String ing = fullMeal.getIngredient(i);
                String meas = fullMeal.getMeasure(i);

                //προσθέτουμε μόνο τα υλικά που υπάρχουν και δεν είναι κενά 
                if (ing != null && !ing.isBlank()) {
                    ingredientsBox.getChildren().add(new Label("- " + ing + " : " + meas));
                }
            }

            // κουμπί προσθήκης στα αγαπημένα
            
            Button favBtn = new Button("Add to Favorites");
            favBtn.setOnAction(e -> {
                MyListStorage.addFavorite(fullMeal);
                new Alert(Alert.AlertType.INFORMATION, "Added to Favorites!").show();
            });
            
            //κουμπί προσθήκης στα μαγειρεμένα
            Button cookedBtn = new Button("Mark as Cooked");
            cookedBtn.setOnAction(e -> {
                MyListStorage.addCooked(fullMeal);
                new Alert(Alert.AlertType.INFORMATION, "Marked as Cooked!").show();
            });

            root.getChildren().addAll(
                    imageView,
                    name,
                    category,
                    area,
                    instructions,
                    ingredientsBox,
                    favBtn,
                    cookedBtn
            );

        } catch (MealApiAppException ex) {
            root.getChildren().add(new Label("Error loading details: " + ex.getMessage()));
        }

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        stage.setScene(new Scene(scrollPane, 500, 700));
        stage.show();
    }
}