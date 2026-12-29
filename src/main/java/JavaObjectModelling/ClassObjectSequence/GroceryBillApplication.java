package JavaObjectModelling.ClassObjectSequence;

/*
 * Q10. Grocery Store Bill Generation
 * A Customer purchases multiple Product objects.
 * BillGenerator calculates the total bill.
 */

import java.util.ArrayList;

class Product {
    String productName;
    double price;
    double quantity;

    Product(String productName, double price, double quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    double calculatePrice() {
        return price * quantity;
    }
}

class Customer {
    String customerName;
    ArrayList<Product> products = new ArrayList<>();

    Customer(String customerName) {
        this.customerName = customerName;
    }

    void purchaseProduct(Product product) {
        products.add(product);
    }
}

class BillGenerator {

    // Calculate the total cost of all purchased products
    double generateBill(Customer customer) {
        double total = 0;

        for (Product product : customer.products) {
            total += product.calculatePrice();
        }

        return total;
    }

    void displayBill(Customer customer) {
        System.out.println("Customer: " + customer.customerName);
        System.out.println("\nPurchased Products:");

        for (Product product : customer.products) {
            System.out.println(product.productName +
                    " - " + product.calculatePrice());
        }

        System.out.println("\nTotal Bill: " +
                generateBill(customer));
    }
}

public class GroceryBillApplication {
    public static void main(String[] args) {

        Customer customer = new Customer("Alice");

        // Products are created for the purchase
        Product p1 = new Product("Apples", 3, 2);
        Product p2 = new Product("Milk", 2, 1);

        // Customer purchases products
        customer.purchaseProduct(p1);
        customer.purchaseProduct(p2);

        BillGenerator generator = new BillGenerator();

        // Generate and display the bill
        generator.displayBill(customer);
    }
}

