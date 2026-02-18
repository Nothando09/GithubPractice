public interface Animalinterface {
     // Define an interface
    void makeSound();    // abstract method (automatically public)
    void move();         // abstract method (no implementation)
}

// Implement the interface
class Dog implements Animalinterface {
    @Override
    public void makeSound() {
        System.out.println("Woof!"); // Must provide implementation
    }
    
    @Override
    public void move() {
        System.out.println("Dog runs on four legs"); // Must provide implementation
    }
}

// Usage
class TestInterface {
    public static void main(String[] args) {
        Animalinterface Dog = new Dog(); // Interface reference, class object,NB ..we do not create objects of an interface
        Dog.makeSound();        // Output: Woof!
        Dog.move();            // Output: Dog runs on four legs
    }
}
   
