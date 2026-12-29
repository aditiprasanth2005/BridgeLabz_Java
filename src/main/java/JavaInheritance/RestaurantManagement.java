package JavaInheritance;

/*
 * Q10. Restaurant Management System with Hybrid Inheritance
 * Person is the superclass.
 * Worker is an interface.
 * Chef and Waiter extend Person and implement Worker.
 */

class RestaurantPerson {
    String name;
    int id;

    RestaurantPerson(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

interface Worker {
    void performDuties();
}

class Chef extends RestaurantPerson implements Worker {
    Chef(String name, int id) {
        super(name, id);
    }

    @Override
    public void performDuties() {
        System.out.println(name + " prepares food.");
    }
}

class Waiter extends RestaurantPerson implements Worker {
    Waiter(String name, int id) {
        super(name, id);
    }

    @Override
    public void performDuties() {
        System.out.println(name + " serves customers.");
    }
}

public class RestaurantManagement {
    public static void main(String[] args) {

        Chef chef = new Chef("Aditi", 101);
        Waiter waiter = new Waiter("Bhavya", 102);

        System.out.println("CHEF DETAILS");
        chef.displayPerson();
        chef.performDuties();

        System.out.println("\nWAITER DETAILS");
        waiter.displayPerson();
        waiter.performDuties();
    }
}
