package JavaClassFundamentals.instanceVsClass;

/*
 * Q1. Product Inventory
 * Create a Product class with productName and price.
 * Use a static variable to count the total products created.
 * Implement instance and static methods to display product details and count.
 */

class Product {
    String productName;
    double price;
    static int totalProducts = 0;

    Product(String name, double p) {
        productName = name;
        price = p;
        totalProducts++;
    }

    void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class ProductInventory {
    public static void main(String[] args) {

        Product p1 = new Product("Laptop", 65000);
        Product p2 = new Product("Mobile", 25000);
        Product p3 = new Product("Headphones", 2000);

        p1.displayProductDetails();
        p2.displayProductDetails();
        p3.displayProductDetails();

        Product.displayTotalProducts();
    }
}