package gr.unipi.MealLabApp;

import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.themealdb.Meal;

/*Η λίστα MyListStorage λειτουργεί ως κεντρικός αποθηκευτικός χώρος για τις λίστες " Favorites" και "cooked" της εφαρμογής.
 Χρησιμοποιεί ObservableLists ώστε οι αλλαγές να ενημερώνουν αυτόματα τα TableView που εμφανίζουν τις λίστες.
 Η κλάση είναι στατική επειδή οι λίστες πρέπει να είναι κοινές και προσβάσιμες απο τα παράθυρα της εφαρμογής.
*/
public class MyListStorage {

	//λίστα αγαπημένων συνταγών
    private static final ObservableList<Meal> favorites = FXCollections.observableArrayList();
    //λίστα μαγειρεμένων συνταγών
    private static final ObservableList<Meal> cooked = FXCollections.observableArrayList();

    
    public static ObservableList<Meal> getFavorites() {
        return favorites;
    }

    public static void addFavorite(Meal meal) {
        boolean exists = favorites.stream()
                .anyMatch(m -> m.getIdMeal().equals(meal.getIdMeal()));

        if (!exists) {
            favorites.add(meal);
            saveToFile();
        }
    }

    public static void removeFavorite(String id) {
        favorites.removeIf(m -> m.getIdMeal().equals(id));
        saveToFile();
    }

    // Λίστα μαγειρεμένων 
    public static ObservableList<Meal> getCooked() {
        return cooked;
    }
    
    //προσθήκη στα αγαπημένα και έλεγχος για διπλότυπα
    public static void addCooked(Meal meal) {
        boolean exists = cooked.stream()
                .anyMatch(m -> m.getIdMeal().equals(meal.getIdMeal()));

        if (!exists) {
            cooked.add(meal);
        }
    }
    public static void moveToCooked(Meal meal) {
    	addCooked(meal);
    	favorites.removeIf(m ->m.getIdMeal().equals(meal.getIdMeal()));
    	saveToFile();
    }

    public static void removeCooked(String id) {
        cooked.removeIf(m -> m.getIdMeal().equals(id));
    }

    

    public static void moveToFavorites(Meal meal) {
        cooked.remove(meal);
        addFavorite(meal);
    }
    
    //Φορτώνει αποθηκευμένα αγαπημένα γεύματα απο το αρχείο JSON. Η μέθοδος καλείται κατα την εκκίνηση της εφαρμογής
    public static void loadFromFile() {
    	try {
    		List<Meal> saved = StorageManager.loadFavorites();
    		favorites.setAll(saved);
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
    }
    
    	//αποθηκεύει τα αγαπημένα στο αρχείο JSON και αποθηκεύεται αυτόματα κάθε φορά που η λίστα αλλάζει
    	public static void saveToFile() {
    		try {
    			StorageManager.saveFavorites(favorites);
    		} catch (Exception s) {
    			s.printStackTrace();
    		}
    	}
    
}