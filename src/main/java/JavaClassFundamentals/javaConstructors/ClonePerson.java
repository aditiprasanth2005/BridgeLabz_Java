package JavaClassFundamentals.javaConstructors;

/*
 * Q3. Copy Constructor - Person
 * Create a Person class with name and age attributes.
 * Implement a copy constructor to copy another person's attributes.
 */

class Person {
    String name;
    int age;

    Person() {
        name = "Not Specified";
        age = 0;
    }

    Person(String n, int a) {
        name = n;
        age = a;
    }

    Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }
}

public class ClonePerson {
    public static void main(String[] args) {
        Person P1 = new Person("aditi", 21);
        Person P2 = new Person(P1);

        System.out.println("Name P1 : " + P1.name);
        System.out.println("Age P1 : " + P1.age);
        System.out.println("Name P2 : " + P2.name);
        System.out.println("Age P2 : " + P2.age);
    }
}