package JavaInheritance;

/*
 * Q1. Animal Hierarchy
 * Animal is the superclass.
 * Dog, Cat and Bird are subclasses.
 * Each subclass overrides makeSound() with its own behaviour.
 */

class Animal {
    String name;
    int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    Dog(String name, int age) {
        super(name, age);
    }

    @Override
    void makeSound() {
        System.out.println(name + " barks");
    }
}

class Cat extends Animal {

    Cat(String name, int age) {
        super(name, age);
    }

    @Override
    void makeSound() {
        System.out.println(name + " meows");
    }
}

class Bird extends Animal {

    Bird(String name, int age) {
        super(name, age);
    }

    @Override
    void makeSound() {
        System.out.println(name + " chirps");
    }
}

public class AnimalHierarchy {
    public static void main(String[] args) {

        Animal dog = new Dog("Bruno", 3);
        Animal cat = new Cat("Kitty", 2);
        Animal bird = new Bird("Tweety", 1);

        // Calling overridden methods using parent references
        dog.makeSound();
        cat.makeSound();
        bird.makeSound();
    }
}
