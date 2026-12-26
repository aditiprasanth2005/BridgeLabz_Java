package javaClassAndObject.Level_1;

/*
 * Question 4: Track Inventory of Items
 * Create an Item class with itemCode, itemName and price.
 * Add methods to display item details and calculate total cost for a given quantity.
 * Hint: Multiply the item price by the quantity to calculate total cost.
 */

class Item {

    int itemCode;
    String itemName;
    double price;

    void displayDetails() {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: " + price);
    }

    double calculateTotalCost(int quantity) {
        return price * quantity;
    }
}

public class ItemInventory {

    public static void main(String[] args) {

        // Create an Item object.
        Item item1 = new Item();

        // Assign values to the item's attributes.
        item1.itemCode = 101;
        item1.itemName = "Notebook";
        item1.price = 50.0;

        // Display item details and calculate total cost.
        item1.displayDetails();
        System.out.println("Total Cost: " + item1.calculateTotalCost(5));
    }
}