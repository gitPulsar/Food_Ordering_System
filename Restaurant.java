/**
 * Restaurant (Member 1). Owns one Menu.
 */
public class Restaurant {
    private final String restaurantId;
    private final String name;
    private int prepTimeMinutes;
    private double rating;
    private Menu menu;

    public Restaurant(String id, String name, int prep, double rating, Menu menu) {
        if (menu == null) throw new IllegalArgumentException("Menu cannot be null.");
        this.restaurantId = id;
        this.name = name;
        setPrepTimeMinutes(prep);
        setRating(rating);
        this.menu = menu;
    }

    public String getRestaurantId() { return restaurantId; }
    public String getName() { return name; }
    public int getPrepTimeMinutes() { return prepTimeMinutes; }
    public double getRating() { return rating; }
    public Menu getMenu() { return menu; }

    public void setPrepTimeMinutes(int mins) {
        if (mins < 0) throw new IllegalArgumentException("Preparation time cannot be negative.");
        this.prepTimeMinutes = mins;
    }

    public void setRating(double rating) {
        if (rating < 0 || rating > 5) throw new IllegalArgumentException("Rating must be between 0 and 5.");
        this.rating = rating;
    }

    public void setMenu(Menu menu) {
        if (menu == null) throw new IllegalArgumentException("Menu cannot be null.");
        this.menu = menu;
    }

    public String getRestaurantInfo() {
        return name + " (Rating: " + rating + "/5, Prep time: " + prepTimeMinutes + " min)";
    }
}
