import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ShoppingCartSystem {

    private static final ArrayList<String> availableItems = new ArrayList<>();
    private static final HashMap<String, Double> priceList = new HashMap<>();
    private static final HashMap<String, Integer> cart = new HashMap<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Predefined items
        availableItems.add("Laptop");
        priceList.put("Laptop", 55000.0);

        availableItems.add("Headphones");
        priceList.put("Headphones", 1999.0);

        availableItems.add("Keyboard");
        priceList.put("Keyboard", 899.0);

        availableItems.add("Mouse");
        priceList.put("Mouse", 499.0);

        availableItems.add("Smartphone");
        priceList.put("Smartphone", 30000.0);

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Available Items");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = getValidInt();

            switch (choice) {
                case 1:
                    viewAvailableItems();
                    break;
                case 2:
                    addItemToCart();
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    calculateTotal();
                    break;
                case 5:
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid option! Please select 1–5.");
            }

        } while (choice != 5);

        sc.close();
    }

    // ===== SAFE INPUT METHODS =====
    private static int getValidInt() {
        while (true) {
            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.print("Invalid input! Enter a valid number: ");
                sc.next(); 
            }
        }
    }

    private static double getValidDouble() {
        while (true) {
            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            } else {
                System.out.print("Invalid input! Enter a valid decimal number: ");
                sc.next(); 
            }
        }
    }

    // ===== FEATURES =====

    public static void viewAvailableItems() {
        System.out.println("\n--- AVAILABLE ITEMS ---");
        for (String item : availableItems) {
            System.out.println(item + " - " + priceList.get(item));
        }
    }

    public static void addItemToCart() {
        sc.nextLine(); 
        System.out.print("\nEnter item name to add: ");
        String item = sc.nextLine();

        if (!availableItems.contains(item)) {
            System.out.println("Item not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = getValidInt();

        if (qty <= 0) {
            System.out.println("Quantity must be greater than 0!");
            return;
        }

        cart.put(item, cart.getOrDefault(item, 0) + qty);

        System.out.println("Item added to cart!");
    }

    public static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nCart is empty!");
            return;
        }

        System.out.println("\n--- YOUR CART ---");
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            String item = entry.getKey();
            int qty = entry.getValue();
            double price = priceList.get(item);

            System.out.println(item + " | Qty: " + qty + " | Price:" + price + " | Subtotal: " + (qty * price));
        }
    }

    public static void calculateTotal() {
        if (cart.isEmpty()) {
            System.out.println("\n Cart is empty! Add items first.");
            return;
        }

        double total = 0;
        for (String item : cart.keySet()) {
            int qty = cart.get(item);
            double price = priceList.get(item);
            total += qty * price;
        }

        System.out.println("\nTotal Amount: " + total);
    }

    public static HashMap<String, Integer> getCart() {
        return cart;
    }
}
