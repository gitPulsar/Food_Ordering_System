/**
 * Thrown when a requested item does not exist on a restaurant's menu.
 */
public class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String itemName) {
        super("Item not found on menu: " + itemName);
    }
}
