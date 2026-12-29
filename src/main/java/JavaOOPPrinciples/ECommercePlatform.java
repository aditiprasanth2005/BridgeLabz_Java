
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q2. E-Commerce Platform
 * Product is an abstract class.
 * Electronics, Clothing and Groceries extend Product.
 * Taxable is an interface.
 * Each product category calculates its own discount and tax.
 */

abstract class Product {
    private int productId;
    private String name;
    private double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    abstract double calculateDiscount();
}

interface Taxable {
    double calculateTax();
    String getTaxDetails();
}

class Electronics extends Product implements Taxable {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.10;
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.18;
    }

    @Override
    public String getTaxDetails() {
        return "Electronics tax: 18%";
    }
}

class Clothing extends Product implements Taxable {

    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.15;
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.05;
    }

    @Override
    public String getTaxDetails() {
        return "Clothing tax: 5%";
    }
}

class Groceries extends Product {

    Groceries(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.02;
    }
}

public class ECommercePlatform {

    // Calculate final price using polymorphism
    static void displayFinalPrice(Product product) {

        double tax = 0;

        if (product instanceof Taxable) {
            Taxable taxable = (Taxable) product;
            tax = taxable.calculateTax();

            System.out.println(taxable.getTaxDetails());
        }

        double discount = product.calculateDiscount();

        double finalPrice =
                product.getPrice() + tax - discount;

        System.out.println("\nProduct: " + product.getName());
        System.out.println("Original Price: " + product.getPrice());
        System.out.println("Tax: " + tax);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + finalPrice);
    }

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Electronics(101, "Laptop", 60000));
        products.add(new Clothing(102, "Jacket", 3000));
        products.add(new Groceries(103, "Rice", 1000));

        for (Product product : products) {
            displayFinalPrice(product);
            System.out.println("--------------------");
        }
    }
}
