package gr.unipi.MealLabApp;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.themealdb.Meal;
import javafx.stage.Stage;
import java.util.List;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;

/*
 Η κλάση MyListCreator είναι υπεύθυνη για την εμφάνιση και τη διαχείριση της λίστας "Favorites".
 Η λίστα αυτή προβάλλεται σε TableView και ο χρήστης μπορεί να δεί λεπτομέρειες της συνταγής με διπλό κλικ, 
 να αφαιρέσει συνταγή απο τα αγαπημένα , να μετακινήσει συνταγή στη λίστα Cooked,
 να φορτώσει αποθηκευμένες συνταγές απο το αρχεί και τέλος να καταρίσει όλη τη λίστα.
 Η κλάση συνεργάζερται άμεσα με το MyListStorage το οποιο κρατάει τις πραγματικές λίστες δεδομένων.
 */
public class MyListCreator {

    private VBox root;
    private TableView<Meal> table;

    //constructor
    public MyListCreator(int width, int height) {
        root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        //πινακας εμφάνισης αγαπημένων
        table = new TableView<>();
        table.setItems(MyListStorage.getFavorites());
        table.setPrefHeight(400);
        table.setStyle("-fx-background-color: #f0f0f0; -fx-font-size: 14px;");
        
        // άνοιγμα παραθύρου λεπτομερειών με διπλό κλίκ
        table.setRowFactory(tv -> {
            TableRow<Meal> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    Meal meal = row.getItem();
                    new MealDetailsWindow(meal).start(new Stage());
                }
            });
            return row;
        });

        //  στήλη εικόνας
        TableColumn<Meal, String> imageCol = new TableColumn<>("Image");
        imageCol.setCellValueFactory(new PropertyValueFactory<>("strMealThumb"));
        imageCol.setCellFactory(col -> new TableCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String url, boolean empty) {
                super.updateItem(url, empty);
                if (empty || url == null || url.isBlank()) {
                    setGraphic(null);
                } else {
                    imageView.setImage(new Image(url, 80, 80, true, true));
                    setGraphic(imageView);

                    Tooltip tip = new Tooltip(getTableView().getItems().get(getIndex()).getStrMeal());
                    Tooltip.install(imageView, tip);
                }
            }
        });

        // στήλη ονόματος
        TableColumn<Meal, String> nameCol = new TableColumn<>("Meal");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("strMeal"));
        nameCol.setStyle("-fx-font-weight: bold;");
        nameCol.setMinWidth(160);

        // στήλη κατάστασης ( favorite/cooked )
        TableColumn<Meal, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cell -> {
            Meal meal = cell.getValue();

            boolean isCooked = MyListStorage.getCooked().stream()
                    .anyMatch(m -> m.getIdMeal().equals(meal.getIdMeal()));

            return new ReadOnlyStringWrapper(isCooked ? "Cooked" : "Favorite");
        });

        // αφαιρεση στήλης
        TableColumn<Meal, Void> removeCol = new TableColumn<>("Remove");
        removeCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Remove");

            {
                btn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
                btn.setOnAction(e -> {
                    Meal meal = getTableView().getItems().get(getIndex());
                    MyListStorage.removeFavorite(meal.getIdMeal());
                    getTableView().setItems(MyListStorage.getFavorites());
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        // στήλη "Mark as Cooked"
        TableColumn<Meal, Void> cookedCol = new TableColumn<>("Cooked");
        cookedCol.setMinWidth(150);
        cookedCol.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Mark as Cooked");

            {
                btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
                btn.setOnAction(e -> {
                    Meal meal = getTableView().getItems().get(getIndex());
                    if (meal != null) {
                        MyListStorage.moveToCooked(meal);
                        getTableView().setItems(MyListStorage.getFavorites());
                    }
                    
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        //  στήλες του πίνακα 
        table.getColumns().addAll(imageCol, nameCol, statusCol, removeCol, cookedCol);

        // κουμπιά κατω μερους 
        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> {
            App.primaryStage.setTitle("Main Window");
            App.primaryStage.setScene(App.mainScene);
        });

        Button clearBtn = new Button("Clear All");
        clearBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-weight: bold;");
        clearBtn.setOnAction(e -> {
        	table.setItems(MyListStorage.getFavorites());
            MyListStorage.getFavorites().clear();
        });
        Button loadBtn = new Button("Load Favorites");
    	//loadBtn.setMinSize(200, 50);
    	loadBtn.setStyle(
    		    "-fx-background-color: #4CAF50; -fx-text-fill: white;-fx-font-weight: bold;-fx-background-radius: 8;-fx-padding: 8 16;");
    	loadBtn.setOnAction(l -> {
	        try {
	            List<Meal> saved = StorageManager.loadFavorites();
	            MyListStorage.getFavorites().setAll(saved);
	            table.setItems(FXCollections.observableList(saved));
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    });

        HBox buttonBar = new HBox(20, backBtn, clearBtn, loadBtn);
        buttonBar.setAlignment(Pos.CENTER);
        buttonBar.setPadding(new Insets(10));

        root.getChildren().addAll(table, buttonBar);
    }

    public Scene createScene() {
        return new Scene(root, 900, 500);
    }

    public VBox getRoot() {
        return root;
    }
}