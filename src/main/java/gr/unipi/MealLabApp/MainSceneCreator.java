package gr.unipi.MealLabApp;

import exception.MealApiAppException;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;
import model.themealdb.Meal;
import services.MealApiService;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;

/*
Η κλάση MainSceneCreator δημιουργεί το αρχικό μενού της εφαρμογής.
Το μενού αποτελεί το κεντρικό σημείο πλοήγησης  και επιτρέπει στον χρήστη:
Να κάνει αναζήτηση συνταγών, να δει τυχαία συνταγή
να ανοίξει τη λίστα αγαπημένων και να ανοίξει τη λίστα μαγειρεμένων συνταγών
Η κλάση υλοποιεί EventHandler<MouseEvent> ώστε να διαχειρίζεται
τα κλικ στα κουμπιά Search, Random Recipe και My List.
*/


public class MainSceneCreator  implements EventHandler<MouseEvent>{
	  FlowPane rootFlowPane;
	    Button searchBtn, randomrecipeBtn, mylistBtn; 
	    int width, height;
	    
	  
	//constructor δημιουργίας UI του αρχικού μενού 
	public MainSceneCreator(int width, int height) {
		this.width=width;
		this.height=height;
	rootFlowPane=new FlowPane();
	var url = getClass().getResource("/resources/images/background.jpg");
	if (url != null) {
	    BackgroundImage bg = new BackgroundImage(
	        new Image(url.toExternalForm()),
	        BackgroundRepeat.NO_REPEAT,
	        BackgroundRepeat.NO_REPEAT,
	        BackgroundPosition.CENTER,
	        new BackgroundSize(
	            BackgroundSize.AUTO,
	            BackgroundSize.AUTO,
	            false,
	            false,
	            true,
	            true
	        )    	        
	    );
	    rootFlowPane.setBackground(new Background(bg));
	} else {
	    System.out.println("No image found: /images/background.jpg");
	}


	
    	searchBtn=new Button("Search");
    	searchBtn.setMinSize(200, 50);
    	randomrecipeBtn=new Button ("Random Recipe");
    	randomrecipeBtn.setMinSize(200, 50);
    	mylistBtn=new Button("My List");
    	mylistBtn.setMinSize(200, 50);
    	Button cookedBtn = new Button("Cooked Recipes");
    	cookedBtn.setMinSize(200, 50);   	
    	cookedBtn.setOnAction(e -> {
    	    CookedListCreator clc = new CookedListCreator(900, 500);
    	    App.primaryStage.setScene(clc.createScene());
    	    
    	});
    	
       rootFlowPane.getChildren().add(searchBtn);
       rootFlowPane.getChildren().add(randomrecipeBtn);
       rootFlowPane.getChildren().add(mylistBtn);
       rootFlowPane.getChildren().add(cookedBtn);
       rootFlowPane.setHgap(10);
       rootFlowPane.setAlignment(Pos.CENTER);
       mylistBtn.setOnMouseClicked(this);
       searchBtn.setOnMouseClicked(this);       
       randomrecipeBtn.setOnMouseClicked(this);
}
	
	  Scene createScene() {
		return new Scene(rootFlowPane, 1000 , 700);
	  }
	
	  //Διαχείριση των κλικ στα κουμπιά του αρχικού μενού.Η μέθοδος καλείται αυτόματα λόγω EventHandler.
	  @Override
	  public void handle(MouseEvent e) {

	      if (e.getSource() == randomrecipeBtn) {
	          try {
	              MealApiService api = new MealApiService();
	              Meal meal = api.getRandomMeal();

	              new MealDetailsWindow(meal).start(new Stage());

	          } catch (MealApiAppException ex) {
	              Alert a = new Alert(Alert.AlertType.ERROR);
	              a.setTitle("API Error");
	              a.setHeaderText(null);
	              a.setContentText(ex.getMessage());
	              a.show();
	          }
	      }

	      if (e.getSource() == searchBtn) {
	          App.primaryStage.setScene(App.searchRecipeScene);
	      }

	      if (e.getSource() == mylistBtn) {
	          App.primaryStage.setScene(App.myListScene);
	      }
	  }
}