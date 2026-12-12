# Food Ordering System

## Project overview

The **Food Ordering System** is a menu-driven Java console application. A customer can select a restaurant, choose food and other menu items, place a standard or priority delivery order, apply a promotional discount, estimate delivery time, track order progress, update contact information, and reroute a priority order.

All prices are displayed in Bangladeshi Taka (Tk).

## Main features

- Customer registration with validation of name, Bangladeshi mobile number, and delivery address.
- Two predefined restaurants:
  - Star Kacchi Ghar
  - Burger Hub
- Menu items grouped into food, drinks, and desserts.
- Item pricing and availability handling.
- Standard delivery and priority delivery.
- Automatic assignment of a dedicated rider to a priority order.
- Quantity-based item selection.
- Promotional discounts:
  - `WELCOME10` — 10% discount.
  - `SAVE50` — Tk 50 flat discount.
- Estimated delivery time based on restaurant preparation time, travel distance, and peak-hour conditions.
- Order status tracking:
  `PLACED → PREPARING → OUT_FOR_DELIVERY → DELIVERED`
- Contact information updates.
- Priority-order address rerouting with an additional fee.
- Input validation and custom exceptions.

## Object-oriented programming concepts

The source code demonstrates the following OOP concepts:

- **Encapsulation:** Classes keep data in fields and expose controlled access through methods.
- **Inheritance:** `DeliveryOrder` extends the abstract `Order` class, and `PriorityDeliveryOrder` extends `DeliveryOrder`.
- **Abstraction:** `Order` is an abstract class, while `Deliverable` defines a delivery-related interface.
- **Polymorphism:** Subclasses override methods such as `calculateTotal()`, `estimateDeliveryTime()`, and `getOrderSummary()`.
- **Method overloading:** Examples include `Customer.updateContact()`, `Order.applyDiscount()`, and `Deliverable.estimateDeliveryTime()`.
- **Exception handling:** `InvalidInputException` and `ItemNotFoundException` handle application-specific errors.

## Source files

| File | Purpose |
|---|---|
| `Main.java` | Application entry point, menus, restaurant setup, order placement, status tracking, and user interaction. |
| `Customer.java` | Customer profile, input validation, and contact updates. |
| `Restaurant.java` | Restaurant information and its associated menu. |
| `Menu.java` | Menu categories, item availability, and item prices. |
| `Order.java` | Abstract base class for orders, order items, discounts, totals, and order status. |
| `Deliverable.java` | Interface defining delivery address, delivery-time estimation, and dispatch operations. |
| `DeliveryOrder.java` | Standard delivery order, delivery fee, address, dispatch, and ETA calculation. |
| `PriorityDeliveryOrder.java` | Priority delivery fee, dedicated rider, priority ETA, and rerouting. |
| `InvalidInputException.java` | Custom exception for invalid input. |
| `ItemNotFoundException.java` | Custom exception for menu items that cannot be found. |

## Requirements

- Java Development Kit (JDK) 8 or later.
- A terminal/command prompt or a Java IDE such as IntelliJ IDEA, Eclipse, or VS Code with Java support.
- No external libraries are required.

## Build and execution instructions

### Option 1: Run using a terminal

1. Extract the project folder.
2. Open a terminal or command prompt.
3. Change the current directory to the folder containing the `.java` files.
4. Compile all source files:

   ```bash
   javac *.java
   ```

5. Run the application:

   ```bash
   java Main
   ```

### Option 2: Run using an IDE

1. Open the project folder in a Java IDE.
2. Ensure all ten `.java` files are in the same source folder.
3. Open `Main.java`.
4. Run the `main` method.

## Basic usage

1. Enter your name, a valid Bangladeshi mobile number, and your default delivery address.
2. Select an option from the main menu.
3. To place an order, select a restaurant.
4. Choose whether to use the default delivery address and whether to request priority delivery.
5. Select menu items and quantities. Enter `0` when you have finished selecting items.
6. Optionally enter a supported promo code.
7. Enter the delivery distance and indicate whether it is peak hour.
8. Use the order ID shown after placement to view or update the order status.

The main menu also provides options to list orders, update customer contact information, and reroute a priority order.

## Important implementation notes

- The application stores customer and order information in memory while it is running. Data is not saved after the program exits.
- The restaurants and their menu items are predefined in `Main.java`.
- The application simulates order processing and delivery; it does not connect to a live restaurant, payment gateway, or delivery service.
- Order IDs begin at `ORD-1001` each time the application starts.

## Team and contribution information

See:
- [`TEAM_MEMBERS.md`](TEAM_MEMBERS.md) for the team credentials.
- [`CONTRIBUTIONS.md`](CONTRIBUTIONS.md) for the class/module contribution breakdown.

The contribution mapping in `CONTRIBUTIONS.md` follows the task-distribution table supplied by the team. The two custom exception files are listed as supporting files because the supplied task distribution does not assign their individual authorship.
