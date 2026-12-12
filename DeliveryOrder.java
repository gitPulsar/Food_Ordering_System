/**
 * Standard delivery order (Member 2).
 */
public class DeliveryOrder extends Order implements Deliverable {
    // Assumed average rider speed ~15 km/h => 4 minutes per km
    private static final int MINUTES_PER_KM = 4;
    private static final int PEAK_EXTRA_MINUTES = 10;

    private String deliveryAddress;
    protected double deliveryFee;

    public DeliveryOrder(String id, Customer cust, Restaurant rest, double sub,
                         String addr, double fee) {
        super(id, cust, rest, sub);
        setDeliveryAddress(addr);
        setDeliveryFee(fee);
    }

    @Override
    public String getDeliveryAddress() { return deliveryAddress; }

    public void setDeliveryAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Delivery address cannot be empty.");
        }
        this.deliveryAddress = address.trim();
    }

    public double getDeliveryFee() { return deliveryFee; }

    public void setDeliveryFee(double fee) {
        if (fee < 0) throw new IllegalArgumentException("Delivery fee cannot be negative.");
        this.deliveryFee = fee;
    }

    /** Total = food subtotal + delivery fee. */
    @Override
    public double calculateTotal() {
        return super.calculateTotal() + deliveryFee;
    }

    @Override
    public void applyDiscount(double flatAmt) {
        super.applyDiscount(flatAmt);
    }

    @Override
    public void applyDiscount(String code, double pct) {
        super.applyDiscount(code, pct);
    }

    @Override
    public String getOrderSummary() {
        return super.getOrderSummary()
             + "Address    : " + deliveryAddress + "\n"
             + String.format("Delivery fee: Tk %.2f%n", deliveryFee)
             + String.format("TOTAL      : Tk %.2f%n", calculateTotal());
    }

    /** Kitchen preparation time + travel time. */
    @Override
    public int estimateDeliveryTime(double distKm) {
        if (distKm < 0) throw new IllegalArgumentException("Distance cannot be negative.");
        return getRestaurant().getPrepTimeMinutes() + (int) Math.ceil(distKm * MINUTES_PER_KM);
    }

    @Override
    public int estimateDeliveryTime(double distKm, boolean peak) {
        int base = estimateDeliveryTime(distKm);
        return peak ? base + PEAK_EXTRA_MINUTES : base;
    }

    @Override
    public void dispatchOrder() {
        // Only an order that is being prepared can be sent out
        if (!PREPARING.equals(status)) {
            throw new IllegalStateException(
                "Cannot dispatch an order whose status is " + status + " (must be PREPARING).");
        }
        status = OUT_FOR_DELIVERY;
        System.out.println(">> Order " + getOrderId() + " dispatched to " + deliveryAddress);
    }
}
