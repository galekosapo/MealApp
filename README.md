# MealLabApp

MealLabApp is a JavaFX desktop application that allows users to search, view, and manage meal recipes using data from TheMealDB API.  
It provides an intuitive graphical interface for browsing meals, viewing detailed recipes, saving favorites, and tracking cooked meals.

  Features

-  Search meals by name  
-  View detailed recipe information  
-  Add meals to your favorites list  
-  Mark meals as cooked  
-  Local storage for favorites and cooked meals  
-  Uses MealApiApp as the backend API service  
-  Clean and user‑friendly JavaFX interface  

Clone the required repositories
MealLabApp depends on the backend project MealApiApp.  
Both repositories must be cloned and imported into Eclipse.

MealLabApp (UI Application) 
https://github.com/galekosapo/MealApp.git 

MealApiApp (Backend API Service)
https://github.com/galekosapo/MealApiApp.git

  Project Structure
src/main/java/gr.unipi.MealLabApp/
    App.java 
    MainSceneCreator.java 
    SearchRecipeCreator.java 
    MealDetailsWindow.java 
    MyListCreator.java 
    CookedListCreator.java 
    MyListStorage.java 
    StorageManager.java 
    RecipeMapper.java 
    RecipeInfo.java 
    SystemInfo.java



 Technologies Used
- Java 17+  
- JavaFX  
- Maven  
- Gson  
- HTTP Client  
- Custom MealApiApp backend  


 How to Run the Application

 Import both into Eclipse
- File -> Import  
- Maven -> Existing Maven Project  
- Select the project folder  
- Finish
  
MealLabApp requires the MealApiApp project to be present in the same Eclipse workspace.
Ensure both projects build successfully 

Make sure JavaFX is configured
If Eclipse asks for JavaFX modules, add: --module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml

4. How to Run the Application
   
Run via Maven (recommended method)
The application uses the JavaFX Maven plugin, so it must be launched through Maven.
Steps in Eclipse:
- Right‑click the project MealLabApp
- Select Run As → Maven Build…
- In the Goals field, enter: javafx:run
- Press Run
This will start the JavaFX application with the correct module‑path and JavaFX configuration.

Run from terminal (alternative)
If you prefer running it manually:
mvn clean javafx:run


##  Local Storage

The app stores user data in: favorites.json 
These files are automatically created and updated.

##  For the Instructor

This project consists of **two separate Maven projects**:

1. **MealApiApp** → Backend API service  
2. **MealLabApp** → JavaFX UI application  

Both must be imported into Eclipse.  
MealLabApp depends on MealApiApp for all API calls.

##  License

This project is for academic use.
