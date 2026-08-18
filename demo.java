// Abstract parent class
abstract class Animal {

    // Abstract method
    abstract void sound();

    // Concrete method
    void eat() {
        System.out.println("Animal eats food");
    }
}

// Child class 1
class Dog extends Animal {

    // Method overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Child class 2
class Cat extends Animal {

    // Method overriding
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

// Main class
public class demo {

    public static void main(String[] args) {

        System.out.println("Demonstration of OOPS Concepts");
        System.out.println("-------------------------------");

        // Polymorphism using parent class reference
        Animal animal1 = new Dog();
        Animal animal2 = new Cat();

        // Calling overridden methods
        animal1.sound();
        animal2.sound();

        // Calling inherited method
        animal1.eat();
        animal2.eat();
    }
}