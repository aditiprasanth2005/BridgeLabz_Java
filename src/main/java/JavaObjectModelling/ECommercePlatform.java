package JavaObjectModelling;

/*
 * Q7. E-commerce Platform
 * An ECommerceCustomer places CustomerOrders.
 * A CustomerOrder aggregates multiple ECommerceProduct objects.
 * Methods demonstrate communication between objects.
 */

import java.util.ArrayList;

class ECommerceProduct {
    String productName;
    double price;

    ECommerceProduct(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }
}

class CustomerOrder {
    int orderId;
    ArrayList<ECommerceProduct> products = new ArrayList<>();

    CustomerOrder(int orderId) {
        this.orderId = orderId;
    }

    // Add an independently created product to an order
    void addProduct(ECommerceProduct product) {
        products.add(product);
    }

    // Calculate the total order value
    double calculateTotal() {
        double total = 0;

        for (ECommerceProduct product : products) {
            total += product.price;
        }

        return total;
    }

    void displayOrder() {
        System.out.println("\nOrder ID: " + orderId);

        for (ECommerceProduct product : products) {
            System.out.println(product.productName +
                    " - " + product.price);
        }

        System.out.println("Total: " + calculateTotal());
    }
}

class ECommerceCustomer {
    String customerName;
    ArrayList<CustomerOrder> orders = new ArrayList<>();

    ECommerceCustomer(String customerName) {
        this.customerName = customerName;
    }

    // Customer places an order
    void placeOrder(CustomerOrder order) {
        orders.add(order);
        System.out.println(customerName +
                " placed Order " + order.orderId);
    }

    void viewOrders() {
        for (CustomerOrder order : orders) {
            order.displayOrder();
        }
    }
}

public class ECommercePlatform {
    public static void main(String[] args) {

        ECommerceCustomer customer = new ECommerceCustomer("Aditi");

        // Products exist independently
        ECommerceProduct p1 = new ECommerceProduct("Laptop", 60000);
        ECommerceProduct p2 = new ECommerceProduct("Mouse", 1000);
        ECommerceProduct p3 = new ECommerceProduct("Keyboard", 2000);

        CustomerOrder o1 = new CustomerOrder(101);
        CustomerOrder o2 = new CustomerOrder(102);

        // Adding products to orders
        o1.addProduct(p1);
        o1.addProduct(p2);
        o2.addProduct(p3);

        // Customer places orders
        customer.placeOrder(o1);
        customer.placeOrder(o2);

        // Customer views all orders
        customer.viewOrders();
    }
}
