package gr.unipi.MealLabApp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import gr.unipi.MealLabApp.MyListCreator;
/**
 * JavaFX App
 */
public class App extends Application{
   static  Scene mainScene, searchRecipeScene , myListScene;
  static  Stage primaryStage; 
    
    @Override
    public void start(Stage primaryStage) {
    	
    	App.primaryStage=primaryStage;
    	//MyListStorage.loadFromFile();
    	
    //main screen
       MainSceneCreator  mainSceneCreator=new MainSceneCreator(900, 500);
       mainScene=mainSceneCreator.createScene();
       //search screen
       SearchRecipeCreator  searchSceneCreator=new SearchRecipeCreator(900, 500);
       searchRecipeScene=searchSceneCreator.createScene();
    //my list screen
       MyListCreator myListCreator = new MyListCreator(900, 500);
       myListScene = myListCreator.createScene();
    //show main window
           
       primaryStage.setTitle("MainFX Window"); 
       primaryStage.setScene(mainScene); 
       primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

  
}
