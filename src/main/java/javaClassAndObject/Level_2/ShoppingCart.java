package javaClassAndObject.Level_2;

/*
 * Question 5: Simulate a Shopping Cart
 * Create a CartItem class with itemName, price and quantity.
 * Add methods to add an item, remove an item and display the total cost.
 * Hint: Update quantity when items are added or removed.
 */

class CartItem {

    String itemName;
    double price;
    int quantity;

    void addItem(int count) {
        if (count > 0) {
            quantity += count;
            System.out.println(count + " item(s) added.");
        }
    }

    void removeItem(int count) {
        if (count > 0 && count <= quantity) {
            quantity -= count;
            System.out.println(count + " item(s) removed.");
        } else {
            System.out.println("Invalid quantity to remove.");
        }
    }

    void displayTotalCost() {
        double totalCost = price * quantity;

        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + totalCost);
    }
}

public class ShoppingCart {

    public static void main(String[] args) {

        // Create a CartItem object.
        CartItem item1 = new CartItem();

        // Assign values to the item's attributes.
        item1.itemName = "Notebook";
        item1.price = 50.0;
        item1.quantity = 0;

        // Add and remove items from the cart.
        item1.addItem(5);
        item1.removeItem(2);

        // Display the final cart details.
        item1.displayTotalCost();
    }
}