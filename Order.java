import java.util.ArrayList;

/**
 * Abstract base order (Member 3). Prices are in Taka (Tk).
 * Status lifecycle: PLACED -> PREPARING -> OUT_FOR_DELIVERY -> DELIVERED
 */
public abstract class Order {
    public static final String PLACED = "PLACED";
    public static final String PREPARING = "PREPARING";
    public static final String OUT_FOR_DELIVERY = "OUT_FOR_DELIVERY";
    public static final String DELIVERED = "DELIVERED";

    private final String orderId;
    private double subtotal;
    protected String status;
    private final Customer customer;
    private final Restaurant restaurant;
    private final ArrayList<String> orderedItems = new ArrayList<>();

    public Order(String id, Customer cust, Restaurant rest, double sub) {
        if (cust == null || rest == null) {
            throw new IllegalArgumentException("Customer and restaurant are required.");
        }
        this.orderId = id;
        this.customer = cust;
        this.restaurant = rest;
        setSubtotal(sub);
        this.status = PLACED;
    }

    public String getOrderId() { return orderId; }
    public double getSubtotal() { return subtotal; }
    public String getStatus() { return status; }
    public Customer getCustomer() { return customer; }
    public Restaurant getRestaurant() { return restaurant; }
    public ArrayList<String> getOrderedItems() { return orderedItems; }

    public void setSubtotal(double subtotal) {
        if (subtotal < 0) throw new IllegalArgumentException("Subtotal cannot be negative.");
        this.subtotal = subtotal;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }
        this.status = status;
    }

    /** Looks up the item's price on the restaurant menu and adds it to the subtotal. */
    public void addOrderItem(String itemName) throws ItemNotFoundException {
        double price = restaurant.getMenu().getItemPrice(itemName); // throws if missing
        orderedItems.add(itemName);
        subtotal += price;
    }

    /** Moves the order to the next stage of its lifecycle. */
    public void advanceStatus() {
        switch (status) {
            case PLACED:           status = PREPARING;        break;
            case PREPARING:        status = OUT_FOR_DELIVERY; break;
            case OUT_FOR_DELIVERY: status = DELIVERED;        break;
            default:
                throw new IllegalStateException("Order is already " + status + ".");
        }
    }

    /** Base total is just the subtotal; subclasses add fees. */
    public double calculateTotal() {
        return subtotal;
    }

    /** Flat discount in Taka. */
    public void applyDiscount(double flatAmount) {
        if (flatAmount <= 0) throw new IllegalArgumentException("Discount must be positive.");
        if (flatAmount > subtotal) throw new IllegalArgumentException(
            String.format("Discount (Tk %.2f) cannot exceed the subtotal (Tk %.2f).", flatAmount, subtotal));
        subtotal -= flatAmount;
    }

    /** Percentage discount using a promo code. */
    public void applyDiscount(String promoCode, double pct) {
        if (promoCode == null || promoCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Promo code cannot be empty.");
        }
        if (pct <= 0 || pct > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100.");
        }
        subtotal -= subtotal * pct / 100.0;
    }

    public String getOrderSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order ID   : ").append(orderId).append("\n");
        sb.append("Customer   : ").append(customer.getName()).append("\n");
        sb.append("Restaurant : ").append(restaurant.getName()).append("\n");
        sb.append("Items      : ").append(orderedItems).append("\n");
        sb.append(String.format("Subtotal   : Tk %.2f%n", subtotal));
        sb.append("Status     : ").append(status).append("\n");
        return sb.toString();
    }
}
