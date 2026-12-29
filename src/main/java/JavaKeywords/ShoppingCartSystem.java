package JavaKeywords;

/*
 * Q4. Shopping Cart System
 * Create a Product class with productName, price, quantity and productID.
 * Use static discount shared by all products.
 * Use this to initialise product details.
 * Use final for productID and instanceof to validate objects.
 */

class Product {
    static double discount = 10; // Shared discount percentage

    String productName;
    double price;
    int quantity;
    final int productID; // Unique product identifier

    Product(String productName, double price, int quantity, int productID) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.productID = productID;
    }

    // Static method to update discount for all products
    static void updateDiscount(double newDiscount) {
        if (newDiscount >= 0 && newDiscount <= 100) {
            discount = newDiscount;
        }
    }

    // Instance method to calculate discounted total
    double calculateTotal() {
        double total = price * quantity;
        return total - (total * discount / 100);
    }

    // Display individual product details
    void displayDetails() {
        System.out.println("Product: " + productName);
        System.out.println("Product ID: " + productID);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Total: " + calculateTotal());
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {

        Product p1 = new Product("Laptop", 60000, 1, 101);
        Product p2 = new Product("Mouse", 1000, 2, 102);

        // Checking product object before processing
        if (p1 instanceof Product) {
            p1.displayDetails();
        }

        System.out.println();

        if (p2 instanceof Product) {
            p2.displayDetails();
        }

        // Updating shared discount for all products
        Product.updateDiscount(15);

        System.out.println("\nAfter updating discount:");

        p1.displayDetails();
        p2.displayDetails();
    }
}