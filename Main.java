import java.util.*;

/**
 * Console application: register, order delivery, track status.
 * All prices are in Bangladeshi Taka (Tk).
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, Order> orders = new LinkedHashMap<>();
    private static final List<Restaurant> restaurants = new ArrayList<>();
    private static final String[] RIDERS = {"Rahim", "Karim", "Jamal", "Sohel"};
    private static final double DELIVERY_FEE = 40.0;   // Tk
    private static final double PRIORITY_FEE = 60.0;   // Tk
    private static int orderCounter = 1001;
    private static Customer customer;

    public static void main(String[] args) {
        try {
            setupRestaurants();
            System.out.println("===== FOOD ORDERING SYSTEM (prices in Taka) =====");
            registerCustomer();

            boolean running = true;
            while (running) {
                printMainMenu();
                int choice = readInt("Choose an option: ");
                try {
                    switch (choice) {
                        case 1: placeOrder();      break;
                        case 2: viewStatus();      break;
                        case 3: updateStatus();    break;
                        case 4: listOrders();      break;
                        case 5: updateProfile();   break;
                        case 6: reroute();         break;
                        case 0: running = false;   break;
                        default: System.out.println("Invalid option, try again.");
                    }
                } catch (InvalidInputException | ItemNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            System.out.println("Thank you for using the system. Goodbye!");
        } catch (NoSuchElementException e) {
            // Happens if the input stream is closed (e.g. Ctrl+D)
            System.out.println("\nInput closed. Exiting.");
        } catch (InvalidInputException e) {
            System.out.println("Setup error: " + e.getMessage());
        }
    }

    // ---------- setup ----------
    private static void setupRestaurants() throws InvalidInputException {
        Menu m1 = new Menu("M1");
        m1.addItem("food", "Chicken Biryani", 280);
        m1.addItem("food", "Beef Tehari", 250);
        m1.addItem("food", "Kacchi Biryani", 350);
        m1.addItem("drink", "Borhani", 60);
        m1.addItem("drink", "Mango Lassi", 90);
        m1.addItem("dessert", "Firni", 70);
        m1.addItem("dessert", "Rasmalai", 100);
        m1.addItem("dessert", "Jilapi", 50, false); // out of stock -> not listed
        restaurants.add(new Restaurant("R1", "Star Kacchi Ghar", 25, 4.5, m1));

        Menu m2 = new Menu("M2");
        m2.addItem("food", "Beef Burger", 320);
        m2.addItem("food", "Chicken Pizza", 550);
        m2.addItem("food", "Fried Chicken (4pc)", 400);
        m2.addItem("drink", "Coca-Cola", 50);
        m2.addItem("drink", "Cold Coffee", 150);
        m2.addItem("dessert", "Brownie", 130);
        restaurants.add(new Restaurant("R2", "Burger Hub", 20, 4.2, m2));
    }

    private static void registerCustomer() {
        // Keep asking until the customer details are valid
        while (customer == null) {
            try {
                String name = readLine("Enter your name: ");
                String phone = readLine("Enter phone (e.g. 01712345678): ");
                String addr = readLine("Enter default delivery address: ");
                customer = new Customer("C1", name, phone, addr);
                System.out.println("Welcome, " + customer.getName() + "!");
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage() + " Please try again.\n");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Place delivery order");
        System.out.println("2. View delivery status");
        System.out.println("3. Update delivery status (simulate progress)");
        System.out.println("4. List all my orders");
        System.out.println("5. Update my contact info");
        System.out.println("6. Reroute a priority order");
        System.out.println("0. Exit");
    }

    // ---------- features ----------
    private static void placeOrder() throws InvalidInputException, ItemNotFoundException {
        // 1. choose restaurant
        System.out.println("\nRestaurants:");
        for (int i = 0; i < restaurants.size(); i++) {
            System.out.println((i + 1) + ". " + restaurants.get(i).getRestaurantInfo());
        }
        int r = readInt("Choose restaurant: ");
        if (r < 1 || r > restaurants.size()) {
            throw new InvalidInputException("No such restaurant.");
        }
        Restaurant rest = restaurants.get(r - 1);

        // 2. delivery address
        String address = customer.getDefaultAddress();
        String useDefault = readLine("Deliver to default address (" + address + ")? (y/n): ");
        if (!useDefault.equalsIgnoreCase("y")) {
            address = readLine("Enter delivery address: ");
        }

        // 3. standard or priority
        boolean priority = readLine("Priority delivery (+Tk " + PRIORITY_FEE + ")? (y/n): ")
                .equalsIgnoreCase("y");
        String id = "ORD-" + (orderCounter++);
        DeliveryOrder order;
        if (priority) {
            String rider = RIDERS[new Random().nextInt(RIDERS.length)];
            order = new PriorityDeliveryOrder(id, customer, rest, 0, address,
                    DELIVERY_FEE, PRIORITY_FEE, rider);
        } else {
            order = new DeliveryOrder(id, customer, rest, 0, address, DELIVERY_FEE);
        }

        // 4. choose items
        List<String> all = new ArrayList<>();
        all.addAll(rest.getMenu().getFoodItems());
        all.addAll(rest.getMenu().getDrinkItems());
        all.addAll(rest.getMenu().getDessertItems());
        System.out.println("\n" + rest.getName() + " menu (" + rest.getMenu().getCategorySummary() + ")");
        for (int i = 0; i < all.size(); i++) {
            System.out.printf("%2d. %-22s Tk %.2f%n", i + 1, all.get(i),
                    rest.getMenu().getItemPrice(all.get(i)));
        }
        while (true) {
            int n = readInt("Item number (0 to finish): ");
            if (n == 0) break;
            if (n < 1 || n > all.size()) {
                System.out.println("Invalid item number.");
                continue;
            }
            int qty = readInt("Quantity: ");
            if (qty < 1) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }
            for (int q = 0; q < qty; q++) order.addOrderItem(all.get(n - 1));
            System.out.println("Added " + qty + " x " + all.get(n - 1));
        }
        if (order.getOrderedItems().isEmpty()) {
            System.out.println("No items selected. Order cancelled.");
            return;
        }

        // 5. optional promo code
        String promo = readLine("Promo code (WELCOME10 / SAVE50, Enter to skip): ");
        if (!promo.isEmpty()) {
            applyPromo(order, promo);
        }

        // 6. estimated time
        double dist = readDouble("Distance to your location (km): ");
        boolean peak = readLine("Is it peak hour? (y/n): ").equalsIgnoreCase("y");
        int eta = order.estimateDeliveryTime(dist, peak);

        orders.put(id, order);
        System.out.println("\n===== ORDER PLACED =====");
        System.out.println(order.getOrderSummary());
        System.out.println("Estimated delivery time: " + eta + " minutes");
    }

    private static void applyPromo(Order order, String code) {
        try {
            if (code.equalsIgnoreCase("WELCOME10")) {
                order.applyDiscount(code, 10);          // 10% off
            } else if (code.equalsIgnoreCase("SAVE50")) {
                order.applyDiscount(50.0);              // Tk 50 off
            } else {
                System.out.println("Invalid promo code. No discount applied.");
                return;
            }
            System.out.println("Promo applied!");
        } catch (IllegalArgumentException e) {
            // e.g. subtotal smaller than the flat discount
            System.out.println("Promo not applied: " + e.getMessage());
        }
    }

    private static Order findOrder() throws InvalidInputException {
        if (orders.isEmpty()) throw new InvalidInputException("You have no orders yet.");
        String id = readLine("Enter order ID (e.g. ORD-1001): ").toUpperCase();
        Order o = orders.get(id);
        if (o == null) throw new InvalidInputException("Order " + id + " not found.");
        return o;
    }

    private static void viewStatus() throws InvalidInputException {
        Order o = findOrder();
        System.out.println(o.getOrderSummary());
        // Simple progress bar over the 4 stages
        String[] stages = {Order.PLACED, Order.PREPARING, Order.OUT_FOR_DELIVERY, Order.DELIVERED};
        StringBuilder sb = new StringBuilder("Progress: ");
        boolean reached = true;
        for (String s : stages) {
            sb.append(reached ? "[x] " : "[ ] ").append(s).append("  ");
            if (s.equals(o.getStatus())) reached = false;
        }
        System.out.println(sb);
    }

    private static void updateStatus() throws InvalidInputException {
        Order o = findOrder();
        // Dispatching must go through the Deliverable interface
        if (Order.PREPARING.equals(o.getStatus()) && o instanceof Deliverable) {
            ((Deliverable) o).dispatchOrder();
        } else {
            o.advanceStatus();
        }
        System.out.println("New status of " + o.getOrderId() + ": " + o.getStatus());
    }

    private static void listOrders() {
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        for (Order o : orders.values()) {
            System.out.printf("%s | %-20s | %-16s | Total: Tk %.2f%n", o.getOrderId(),
                    o.getRestaurant().getName(), o.getStatus(), o.calculateTotal());
        }
    }

    private static void updateProfile() throws InvalidInputException {
        String phone = readLine("New phone: ");
        String addr = readLine("New address (Enter to keep current): ");
        if (addr.isEmpty()) customer.updateContact(phone);
        else customer.updateContact(phone, addr);
        System.out.println("Profile updated: " + customer);
    }

    private static void reroute() throws InvalidInputException {
        Order o = findOrder();
        if (!(o instanceof PriorityDeliveryOrder)) {
            throw new InvalidInputException("Only priority orders can be rerouted.");
        }
        String addr = readLine("New address: ");
        double fee = readDouble("Extra fee in Tk: ");
        ((PriorityDeliveryOrder) o).reroutePriorityDelivery(addr, fee);
    }

    // ---------- safe input helpers ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    /** Keeps asking until a valid integer is typed. */
    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Keeps asking until a valid non-negative number is typed. */
    private static double readDouble(String prompt) {
        while (true) {
            try {
                double d = Double.parseDouble(readLine(prompt));
                if (d < 0) {
                    System.out.println("Value cannot be negative.");
                    continue;
                }
                return d;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
