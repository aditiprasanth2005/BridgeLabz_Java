
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q6. Online Food Delivery System
 * FoodItem is an abstract class.
 * VegItem and NonVegItem extend FoodItem.
 * Discountable is an interface.
 * Polymorphism handles different food items.
 */

abstract class FoodItem {
    private String itemName;
    private double price;
    private int quantity;

    FoodItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters with validation
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    abstract double calculateTotalPrice();

    void getItemDetails() {
        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
}

interface Discountable {
    double applyDiscount();
    String getDiscountDetails();
}

class VegItem extends FoodItem implements Discountable {

    VegItem(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    double calculateTotalPrice() {
        return getPrice() * getQuantity();
    }

    @Override
    public double applyDiscount() {
        return calculateTotalPrice() * 0.10;
    }

    @Override
    public String getDiscountDetails() {
        return "Vegetarian item discount: 10%";
    }
}

class NonVegItem extends FoodItem implements Discountable {

    NonVegItem(String name, double price, int quantity) {
        super(name, price, quantity);
    }

    @Override
    double calculateTotalPrice() {
        double additionalCharge = 20;
        return (getPrice() + additionalCharge) * getQuantity();
    }

    @Override
    public double applyDiscount() {
        return calculateTotalPrice() * 0.05;
    }

    @Override
    public String getDiscountDetails() {
        return "Non-vegetarian item discount: 5%";
    }
}

public class OnlineFoodDeliverySystem {
    public static void main(String[] args) {

        ArrayList<FoodItem> order = new ArrayList<>();

        order.add(new VegItem("Paneer Rice", 150, 2));
        order.add(new NonVegItem("Chicken Biryani", 200, 1));

        double grandTotal = 0;

        for (FoodItem item : order) {

            item.getItemDetails();

            double total = item.calculateTotalPrice();

            Discountable discountable = (Discountable) item;

            double discount = discountable.applyDiscount();

            double finalPrice = total - discount;

            System.out.println(discountable.getDiscountDetails());
            System.out.println("Total: " + total);
            System.out.println("Discount: " + discount);
            System.out.println("Final Price: " + finalPrice);

            grandTotal += finalPrice;

            System.out.println("--------------------");
        }

        System.out.println("Grand Total: " + grandTotal);
    }
}
