package gr.unipi.MealLabApp;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import model.themealdb.Meal;
import services.MealApiService;
import exception.MealApiAppException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.TableCell;
import java.util.ArrayList;
import java.util.List;
import javafx.stage.*;

// Η κλάση είναι υπεύθυνη για την αναζήτηση συνταγών. Ο χρήστης μπορει να εισάγει το όνομα συνταγής και να δει τα αποτελέσματα σε πίνακα με όλες τις πληροφορίες
public class SearchRecipeCreator {

    GridPane rootGridPane, inputFieldsPane;
    FlowPane buttonFlowPane;
    Button backBtn, dosearchBtn, randomrecipeBtn;
    Label textLbl;
    TextField paramField;
    TableView<RecipeInfo> recipeTableView;
    private int width;
    private int height;
    
//constructor που αρχικοποιεί το UI της καρτέλας αναζήτησης
    
    public SearchRecipeCreator(int width, int height) {
        this.width = width;
        this.height = height;

        //βασικα containers για τη διάταξη των στοιχείων μιας συνταγής
        rootGridPane = new GridPane();
        inputFieldsPane = new GridPane();
        buttonFlowPane = new FlowPane();

        //ετικέτα και πεδίο εισαγωγής ονόματος συνταγής
        textLbl = new Label("Search Recipe:");
        paramField = new TextField();
        //κουμπι επιστροφής στο αρχικό μενού
        backBtn = new Button("Back");
        backBtn.setOnAction(e -> {
            App.primaryStage.setTitle("Main Window");
            App.primaryStage.setScene(App.mainScene);
            
            
        });      
        // Ρύθμιση πίνακα αποτελεσμάτων 
        
        recipeTableView = new TableView<>();
        recipeTableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                RecipeInfo selected = recipeTableView.getSelectionModel().getSelectedItem();
                if (selected != null) {

                    // Μετατροπή RecipeInfo σε Meal
                    Meal meal = RecipeMapper.toMeal(selected);

                    // Άνοιγμα παραθύρου λεπτομερειών
                    new MealDetailsWindow(meal).start(new Stage());
                }
            }
        });
        recipeTableView.setPrefWidth(750);
        recipeTableView.setPrefHeight(600);
        //Στήλη ονόματος συνταγής
        TableColumn<RecipeInfo, String> nameColumn = new TableColumn<>("Recipe");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(250);
        //Στήλη εικόνας συνταγής
        TableColumn<RecipeInfo, String> thumbColumn = new TableColumn<>("Image");
        thumbColumn.setCellValueFactory(new PropertyValueFactory<>("thumbnail"));
        //Προσαρμοσμένο κελί για εμφάνιση εικόνας
        thumbColumn.setCellFactory(col -> new TableCell<RecipeInfo, String>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String url, boolean empty) {
                super.updateItem(url, empty);

                if (empty || url == null || url.isBlank()) {
                    setGraphic(null);
                    return;
                }
                //φόρτωση εικόνας σε μικρογραφία
                imageView.setImage(new Image(url, 80, 80, true, true));
                setGraphic(imageView);
            }
        });

        recipeTableView.getColumns().addAll(nameColumn, thumbColumn);

        //κουμπί αναζήτησης
        dosearchBtn = new Button("Search");

        dosearchBtn.setOnAction(e -> {
            try {
                String query = paramField.getText().trim();
                
                //κλήση στο API για αναζήτηση συνταγών
                MealApiService api = new MealApiService();
                List<Meal> meals = api.searchMeals(query);

                //αν δεν βρεθούν αποτελέσματα γίνεται ενημέρωση χρήστη
                if (meals == null || meals.isEmpty()) {
                    Alert a = new Alert(Alert.AlertType.INFORMATION);
                    a.setContentText("No recipes found for: " + query);
                    a.show();
                    return;
                }

                List<RecipeInfo> recipeInfos = new ArrayList<>();
                for (Meal m : meals) {
                    recipeInfos.add(RecipeMapper.fromMeal(m));
                }

                recipeTableView.getItems().setAll(recipeInfos);

                //εμφάνιση σφάλματος API
            } catch (MealApiAppException ex) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText(ex.getMessage());
                a.show();
            }
        });
        
        // κουμπί τυχαίας συνταγής
        randomrecipeBtn = new Button("Random Recipe");
        
        randomrecipeBtn.setOnAction(e -> {
            try {
                MealApiService api = new MealApiService();
                //κλήση API για τυχαία συνταγή
                Meal meal = api.getRandomMeal();

                //μετατροπή σε RecipeInfo για σωστη εμφάνιση στον πίνακα
                RecipeInfo info = RecipeMapper.fromMeal(meal);

                recipeTableView.getItems().clear();
                recipeTableView.getItems().add(info);

            } catch (MealApiAppException ex) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText(ex.getMessage());
                a.show();
            }
        });
        
        // στοιχεία UI 
        
        buttonFlowPane.getChildren().add(backBtn);
        buttonFlowPane.setAlignment(Pos.CENTER);

        inputFieldsPane.add(textLbl, 0, 0);
        inputFieldsPane.add(paramField, 1, 0);
        inputFieldsPane.add(dosearchBtn, 1, 1);
        inputFieldsPane.setVgap(10);
        inputFieldsPane.setHgap(10);
        inputFieldsPane.add(randomrecipeBtn, 1, 2);
        rootGridPane.add(recipeTableView, 0, 0);
        rootGridPane.add(inputFieldsPane, 1, 0);
        rootGridPane.add(buttonFlowPane, 0, 1);
    }
    //δημιουργία και επιστροφή του scene της οθόνης αναζήτησης
    public Scene createScene() {
        return new Scene(rootGridPane, 1000, 700);
    }
}