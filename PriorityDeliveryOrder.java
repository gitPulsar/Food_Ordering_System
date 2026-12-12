/**
 * Priority (express) delivery with a dedicated rider (Member 5).
 */
public class PriorityDeliveryOrder extends DeliveryOrder {
    private double priorityFee;
    private String dedicatedRiderName;

    public PriorityDeliveryOrder(String id, Customer c, Restaurant r, double sub,
                                 String addr, double fee, double pFee, String rider) {
        super(id, c, r, sub, addr, fee);
        setPriorityFee(pFee);
        setDedicatedRiderName(rider);
    }

    public double getPriorityFee() { return priorityFee; }

    public void setPriorityFee(double fee) {
        if (fee < 0) throw new IllegalArgumentException("Priority fee cannot be negative.");
        this.priorityFee = fee;
    }

    public String getDedicatedRiderName() { return dedicatedRiderName; }

    public void setDedicatedRiderName(String riderName) {
        if (riderName == null || riderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Rider name cannot be empty.");
        }
        this.dedicatedRiderName = riderName.trim();
    }

    /** Total = subtotal + delivery fee + priority fee. */
    @Override
    public double calculateTotal() {
        return super.calculateTotal() + priorityFee;
    }

    /** Total including an optional tip for the rider. */
    public double calculateTotal(double riderTip) {
        if (riderTip < 0) throw new IllegalArgumentException("Tip cannot be negative.");
        return calculateTotal() + riderTip;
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
             + "** PRIORITY ORDER **\n"
             + String.format("Priority fee: Tk %.2f%n", priorityFee)
             + "Rider      : " + dedicatedRiderName + "\n";
    }

    /** Priority orders are 40% faster because the rider is dedicated. */
    @Override
    public int estimateDeliveryTime(double distKm) {
        return (int) Math.ceil(super.estimateDeliveryTime(distKm) * 0.6);
    }

    @Override
    public int estimateDeliveryTime(double distKm, boolean peak) {
        // Dedicated riders are less affected by peak hours: only 5 extra minutes
        return estimateDeliveryTime(distKm) + (peak ? 5 : 0);
    }

    @Override
    public void dispatchOrder() {
        super.dispatchOrder();
        System.out.println(">> Dedicated rider " + dedicatedRiderName + " is on the way (PRIORITY).");
    }

    /** Changes the delivery address mid-way, for an extra fee in Taka. */
    public void reroutePriorityDelivery(String addr, double extraFee) {
        if (DELIVERED.equals(status)) {
            throw new IllegalStateException("Order already delivered; cannot reroute.");
        }
        if (extraFee < 0) throw new IllegalArgumentException("Extra fee cannot be negative.");
        setDeliveryAddress(addr);           // validates the new address
        setDeliveryFee(deliveryFee + extraFee);
        System.out.println(">> Rerouted to " + getDeliveryAddress()
                + String.format(" (extra Tk %.2f)", extraFee));
    }
}
