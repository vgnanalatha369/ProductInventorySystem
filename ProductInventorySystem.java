
import java.util.*;

public class ProductInventorySystem {

    static Scanner sc = new Scanner(System.in);

    // Required Collections
    static HashSet<String> categories = new HashSet<>();
    static TreeSet<String> sortedCategories = new TreeSet<>();
    static LinkedHashSet<String> recentlyAdded = new LinkedHashSet<>();
    static HashMap<Integer, Integer> inventory = new HashMap<>();

    // Additional product details
    static HashMap<Integer, String> productNames = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> productPrices = new HashMap<>();

    // Input methods
    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer!");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
            }
        }
    }

    static String readString(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    // 1. Add Product
    static void addProduct() {

        int id = readInt("Enter Product ID: ");

        if (inventory.containsKey(id)) {
            System.out.println("Product ID Already Exists!");
            return;
        }

        String name = readString("Enter Product Name: ");

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty!");
            return;
        }

        String category = readString("Enter Category: ");

        if (category.isEmpty()) {
            System.out.println("Category cannot be empty!");
            return;
        }

        double price = readDouble("Enter Product Price: ");
        int quantity = readInt("Enter Available Quantity: ");

        if (price < 0 || quantity < 0) {
            System.out.println("Price and quantity cannot be negative!");
            return;
        }

        inventory.put(id, quantity);
        productNames.put(id, name);
        productCategories.put(id, category);
        productPrices.put(id, price);

        categories.add(category);
        recentlyAdded.add(name);

        System.out.println("Product Added Successfully!");
    }

    // 2. Display All Products
    static void displayProducts() {

        if (inventory.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n---------- PRODUCT INVENTORY ----------");

        System.out.printf("%-10s %-15s %-15s %-12s %-10s%n",
                "ID", "Product", "Category", "Price", "Quantity");

        for (int id : inventory.keySet()) {

            System.out.printf("%-10d %-15s %-15s %-12.2f %-10d%n",
                    id,
                    productNames.get(id),
                    productCategories.get(id),
                    productPrices.get(id),
                    inventory.get(id));
        }

        System.out.println("\nTotal Products: " + inventory.size());
    }

    // 3. Search Product
    static void searchProduct() {

        int id = readInt("Enter Product ID: ");

        if (inventory.containsKey(id)) {

            System.out.println("\nProduct Found!");
            System.out.println("Product ID: " + id);
            System.out.println("Product Name: " + productNames.get(id));
            System.out.println("Category: " + productCategories.get(id));
            System.out.println("Price: " + productPrices.get(id));
            System.out.println("Available Quantity: " + inventory.get(id));

        } else {
            System.out.println("Product Not Found!");
        }
    }

    // 4. Update Product Quantity
    static void updateQuantity() {

        int id = readInt("Enter Product ID: ");

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        System.out.println("Product: " + productNames.get(id));
        System.out.println("Current Quantity: " + inventory.get(id));

        int quantity = readInt("Enter New Stock Arrival Quantity: ");

        if (quantity <= 0) {
            System.out.println("Enter a positive quantity!");
            return;
        }

        inventory.put(id, inventory.get(id) + quantity);

        System.out.println("Stock Updated Successfully!");
        System.out.println("Available Quantity: " + inventory.get(id));
    }

    // 5. Sell Product
    static void sellProduct() {

        int id = readInt("Enter Product ID: ");

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        int available = inventory.get(id);

        System.out.println("Available Stock: " + available);

        int sold = readInt("Enter Quantity Sold: ");

        if (sold <= 0) {
            System.out.println("Enter a positive quantity!");
        } else if (sold > available) {
            System.out.println("Insufficient Stock!");
        } else {

            inventory.put(id, available - sold);

            System.out.println("Sale Completed Successfully!");
            System.out.println("Product: " + productNames.get(id));
            System.out.println("Remaining Quantity: " + inventory.get(id));
        }
    }

    // 6. Remove Product
    static void removeProduct() {

        int id = readInt("Enter Product ID: ");

        if (!inventory.containsKey(id)) {
            System.out.println("Product Not Found!");
            return;
        }

        String category = productCategories.get(id);

        inventory.remove(id);
        productNames.remove(id);
        productCategories.remove(id);
        productPrices.remove(id);

        // Remove category only if no other product uses it
        if (!productCategories.containsValue(category)) {
            categories.remove(category);
        }

        // Recently added history is maintained separately

        System.out.println("Product Removed Successfully!");
    }

    // 7. Category Management
    static void manageCategories() {

        System.out.println("\n------ CATEGORY MANAGEMENT ------");
        System.out.println("1. Add Category");
        System.out.println("2. Search Category");
        System.out.println("3. Remove Category");

        int choice = readInt("Enter Your Choice: ");

        switch (choice) {

            case 1: {
                String category = readString("Enter Category Name: ");

                if (category.isEmpty()) {
                    System.out.println("Category cannot be empty!");
                } else if (categories.add(category)) {
                    System.out.println("Category Added Successfully!");
                } else {
                    System.out.println("Category Already Exists!");
                }
                break;
            }

            case 2: {
                String category = readString("Enter Category to Search: ");

                if (categories.contains(category)) {
                    System.out.println("Category Found!");
                } else {
                    System.out.println("Category Not Found!");
                }
                break;
            }

            case 3: {
                String category = readString("Enter Category to Remove: ");

                if (!categories.contains(category)) {
                    System.out.println("Category Not Found!");
                } else if (productCategories.containsValue(category)) {
                    System.out.println("Cannot Remove! Products Use This Category.");
                } else {
                    categories.remove(category);
                    System.out.println("Category Removed Successfully!");
                }
                break;
            }

            default:
                System.out.println("Invalid Choice!");
        }
    }

    // 8. Display Unique Categories
    static void displayCategories() {

        System.out.println("\n--------- PRODUCT CATEGORIES ---------");

        if (categories.isEmpty()) {
            System.out.println("No Categories Available!");
        } else {
            for (String category : categories) {
                System.out.println(category);
            }
        }

        System.out.println("Total Unique Categories: " + categories.size());
    }

    // 9. Display Sorted Categories
    static void displaySortedCategories() {

        sortedCategories.clear();
        sortedCategories.addAll(categories);

        System.out.println("\n--------- SORTED CATEGORIES ---------");

        if (sortedCategories.isEmpty()) {
            System.out.println("No Categories Available!");
            return;
        }

        System.out.println("Alphabetical Order:");

        for (String category : sortedCategories) {
            System.out.println(category);
        }

        System.out.println("First Category: " + sortedCategories.first());
        System.out.println("Last Category: " + sortedCategories.last());

        System.out.println("\nDescending Order:");

        for (String category : sortedCategories.descendingSet()) {
            System.out.println(category);
        }
    }

    // 10. Recently Added Products
    static void manageRecentlyAdded() {

        System.out.println("\n------ RECENTLY ADDED PRODUCTS ------");
        System.out.println("1. Display Recently Added Products");
        System.out.println("2. Search Product");
        System.out.println("3. Remove Product from Recent List");

        int choice = readInt("Enter Your Choice: ");

        switch (choice) {

            case 1:
                if (recentlyAdded.isEmpty()) {
                    System.out.println("No Recently Added Products!");
                } else {
                    for (String name : recentlyAdded) {
                        System.out.println(name);
                    }
                    System.out.println("Total Unique Products: " + recentlyAdded.size());
                }
                break;

            case 2: {
                String name = readString("Enter Product Name: ");

                if (recentlyAdded.contains(name)) {
                    System.out.println("Product Found!");
                } else {
                    System.out.println("Product Not Found!");
                }
                break;
            }

            case 3: {
                String name = readString("Enter Product Name to Remove: ");

                if (recentlyAdded.remove(name)) {
                    System.out.println("Product Removed from Recent List!");
                } else {
                    System.out.println("Product Not Found!");
                }
                break;
            }

            default:
                System.out.println("Invalid Choice!");
        }
    }

    // 11. Generate Inventory Report
    static void generateReport() {

        System.out.println("\n========== INVENTORY REPORT ==========");

        displayProducts();

        int totalUnits = 0;
        int highestQuantity = -1;
        int highestProductId = -1;

        System.out.println("\nProducts With Quantity Below 5:");

        boolean found = false;

        for (int id : inventory.keySet()) {

            int quantity = inventory.get(id);

            totalUnits += quantity;

            if (quantity < 5) {
                System.out.println(productNames.get(id)
                        + " - Quantity: " + quantity);
                found = true;
            }

            if (quantity > highestQuantity) {
                highestQuantity = quantity;
                highestProductId = id;
            }
        }

        if (!found) {
            System.out.println("No Low Stock Products!");
        }

        System.out.println("\nTotal Available Units: " + totalUnits);

        if (highestProductId != -1) {

            System.out.println("Product With Highest Stock: "
                    + productNames.get(highestProductId));

            System.out.println("Highest Available Quantity: "
                    + highestQuantity);
        } else {
            System.out.println("No Products Available!");
        }

        System.out.println("\nAll Unique Categories:");

        for (String category : categories) {
            System.out.println(category);
        }

        System.out.println("Total Unique Categories: " + categories.size());

        System.out.println("\n======================================");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========================================");
            System.out.println("       PRODUCT INVENTORY SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Manage Product Categories");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateQuantity();
                    break;

                case 5:
                    sellProduct();
                    break;

                case 6:
                    removeProduct();
                    break;

                case 7:
                    manageCategories();
                    break;

                case 8:
                    displayCategories();
                    break;

                case 9:
                    displaySortedCategories();
                    break;

                case 10:
                    manageRecentlyAdded();
                    break;

                case 11:
                    generateReport();
                    break;

                case 12:
                    System.out.println("Thank You! Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 12);

        sc.close();
    }
}
