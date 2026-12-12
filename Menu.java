import java.util.ArrayList;
import java.util.HashMap;

/**
 * Restaurant menu (Member 1). All prices are in Bangladeshi Taka (Tk).
 */
public class Menu {
    private final String menuId;
    private ArrayList<String> foodItems = new ArrayList<>();
    private ArrayList<String> drinkItems = new ArrayList<>();
    private ArrayList<String> dessertItems = new ArrayList<>();
    private final HashMap<String, Double> itemPrices = new HashMap<>();

    public Menu(String menuId) {
        this.menuId = menuId;
    }

    public String getMenuId() { return menuId; }
    public ArrayList<String> getFoodItems() { return foodItems; }
    public ArrayList<String> getDrinkItems() { return drinkItems; }
    public ArrayList<String> getDessertItems() { return dessertItems; }

    public void setFoodItems(ArrayList<String> items) { this.foodItems = new ArrayList<>(items); }
    public void setDrinkItems(ArrayList<String> items) { this.drinkItems = new ArrayList<>(items); }
    public void setDessertItems(ArrayList<String> items) { this.dessertItems = new ArrayList<>(items); }

    /** Adds an available item. */
    public void addItem(String cat, String name, double price) throws InvalidInputException {
        addItem(cat, name, price, true);
    }

    /**
     * Adds an item. If avail is false the item is out of stock and is not
     * listed on the menu, so customers cannot order it.
     */
    public void addItem(String cat, String name, double price, boolean avail) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Item name cannot be empty.");
        }
        if (price <= 0) {
            throw new InvalidInputException("Price must be greater than 0 Tk for item: " + name);
        }
        if (cat == null) {
            throw new InvalidInputException("Category cannot be null.");
        }
        if (!avail) {
            return; // out of stock -> skip
        }

        ArrayList<String> target;
        switch (cat.trim().toLowerCase()) {
            case "food":    target = foodItems;    break;
            case "drink":   target = drinkItems;   break;
            case "dessert": target = dessertItems; break;
            default:
                throw new InvalidInputException("Unknown category '" + cat + "'. Use food, drink or dessert.");
        }
        if (!target.contains(name)) {
            target.add(name);       // avoid duplicates in the list
        }
        itemPrices.put(name, price); // re-adding an item just updates its price
    }

    /** Returns the price in Taka or throws if the item is not on the menu. */
    public double getItemPrice(String itemName) throws ItemNotFoundException {
        Double price = itemPrices.get(itemName);
        if (price == null) {
            throw new ItemNotFoundException(itemName);
        }
        return price;
    }

    public int getTotalItemCount() {
        return foodItems.size() + drinkItems.size() + dessertItems.size();
    }

    public String getCategorySummary() {
        return "Food: " + foodItems.size() + ", Drinks: " + drinkItems.size()
                + ", Desserts: " + dessertItems.size();
    }
}
