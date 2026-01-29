package gr.unipi.MealLabApp;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.themealdb.Meal;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class StorageManager {
//κοινό αντικείμενο Gson για ολη την κλάση για JSON serialization/deserialization 
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
//μετατροπή της λίστας meal σε json string και εγγραφη στο favorites
    public static void saveFavorites(List<Meal> meals) throws Exception {
        String json = gson.toJson(meals);
        Files.writeString(Path.of("favorites.json"), json);
        System.out.println("Saving to: " + Path.of("favorites.json").toAbsolutePath());
    }
//φορτωση αγαπημενων
    public static List<Meal> loadFavorites() throws Exception {
        if (!Files.exists(Path.of("favorites.json"))) {
            return List.of();
        }
        String json = Files.readString(Path.of("favorites.json"));
        Meal[] arr = gson.fromJson(json, Meal[].class);
        return Arrays.asList(arr);
    }
}
