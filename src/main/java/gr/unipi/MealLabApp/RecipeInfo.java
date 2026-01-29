package gr.unipi.MealLabApp;



public class RecipeInfo {

    private String id;
    private String name;
    private String thumbnail;

    public RecipeInfo(String id, String name, String thumbnail) {
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getThumbnail() {
        return thumbnail;
    }
}


