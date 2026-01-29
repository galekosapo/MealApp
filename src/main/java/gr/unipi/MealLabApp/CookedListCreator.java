package gr.unipi.MealLabApp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.themealdb.Meal;


/*
Η κλάση CookedListCreator είναι υπεύθυνη για την εμφάνιση της λίστας
"Cooked Recipes", δηλαδή των συνταγών που ο χρήστης έχει μαγειρέψει.
Η λίστα προβάλλεται σε TableView και ο χρήστης μπορεί:
Nα δει εικόνα και όνομα της συνταγής, να μετακινήσει μια συνταγή πίσω στα Favorites
να επιστρέψει στο αρχικό μενού.
Η κλάση συνεργάζεται με το MyListStorage, το οποίο διατηρεί τις πραγματικές λίστες δεδομένων της εφαρμογής.
 */

public class CookedListCreator {

    private VBox root;
    private TableView<Meal> table;
    
//constructor ui λίστας μαγειρεμένων
    @SuppressWarnings("deprecation")
	public CookedListCreator(int width, int height) {
        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        table = new TableView<>();
        table.setItems(MyListStorage.getCooked());
        table.setPrefHeight(400);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // IMAGE COLUMN
        TableColumn<Meal, String> imageCol = new TableColumn<>("Image");
        imageCol.setCellValueFactory(new PropertyValueFactory<>("strMealThumb"));
        imageCol.setCellFactory(col -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String url, boolean empty) {
                super.updateItem(url, empty);
                if (empty || url == null) {
                    setGraphic(null);
                } else {
                    imageView.setImage(new Image(url, 80, 80, true, true));
                    setGraphic(imageView);
                }
            }
        });

        // NAME COLUMN
        TableColumn<Meal, String> nameCol = new TableColumn<>("Meal");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("strMeal"));

        // MOVE BACK TO FAVORITES
        TableColumn<Meal, Void> moveCol = new TableColumn<>("Move");
        moveCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("To Favorites");

            {
                btn.setOnAction(e -> {
                    Meal meal = getTableView().getItems().get(getIndex());
                    MyListStorage.moveToFavorites(meal);
                    getTableView().getItems().remove(meal); // remove from UI
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        table.getColumns().addAll(imageCol, nameCol, moveCol);

        // BACK TO MENU BUTTON
        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> {
            App.primaryStage.setScene(App.mainScene);
        });

        root.getChildren().addAll(table, backBtn);
    }

    public Scene createScene() {
        return new Scene(root, 900, 500);
    }
}