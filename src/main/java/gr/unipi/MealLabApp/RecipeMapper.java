package gr.unipi.MealLabApp;

import model.themealdb.Meal;

/* Η κλάση RecipeMapper λειτουργεί ως ενδιάμεσος μετατροπέας ( mapper ) ανάμεσα στα αντικείμενα Meal 
που επιστρέφει το API και στα αντικείμενα RecipeInfo που εμφανίζονται στο TableView του UI.
Ο λόγος ύπαρξης της κλάσης είναι οτι το API επιστρέφει πολύ περισσότερα δεδομένα απο όσα χρειάζεται το TableView.
Για λόγους απόδοσης του UI εμφανίζονται μόνο τα βασικά στοιχεία (id, name, thumbnail ).
Στην πιο βασική λειτουργία που μας εξυπηρετεί είναι όταν ο χρήσης κάνει διπλό κλίκ σε μια συνταγή
το UI πρέπει να μετατρέψει ξανά το RecipeInfo σε Meal ώστε να ανόιξει το MealDetailsWindow
Η κλάση αυτή εξασφαλίζει οτι η μετατροπή γίνεται με σωστό και συνεπή τρόπο.
*/
public class RecipeMapper {

    // Μετατροπή Meal σε RecipeInfo (για το TableView)
    public static RecipeInfo fromMeal(Meal meal) {
        if (meal == null) return null;

        return new RecipeInfo(
            meal.getIdMeal(),
            meal.getStrMeal(),
            meal.getStrMealThumb()
        );
    }

    // Μετατροπή RecipeInfo σε Meal (για το MealDetailsWindow)
    public static Meal toMeal(RecipeInfo info) {
        if (info == null) return null;

        Meal meal = new Meal();
        meal.setIdMeal(info.getId());
        meal.setStrMeal(info.getName());
        meal.setStrMealThumb(info.getThumbnail());

        return meal;
    }
}