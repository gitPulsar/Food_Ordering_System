/**
 * Contract for anything that can be delivered (Member 2).
 */
public interface Deliverable {
    String getDeliveryAddress();

    /** Estimated delivery time in minutes for the given distance. */
    int estimateDeliveryTime(double distKm);

    /** Same as above but adds extra time when the system is in peak hours. */
    int estimateDeliveryTime(double distKm, boolean peak);

    /** Sends the order out for delivery. */
    void dispatchOrder();
}
