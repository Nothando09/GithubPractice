//Static vs Instance Methods

class Counter {
    private static int staticCount = 0;    // Static variable - shared by all
    private int instanceCount = 0;         // Instance variable - unique per object
    
    // Static method - can only access static variables/methods
    public static void incrementStatic() {
        staticCount++;
        // instanceCount++; // ERROR! Cannot access instance variable
        // incrementInstance(); // ERROR! Cannot call instance method
    }
    
    // Instance method - can access both static and instance variables/methods
    public void incrementInstance() {
        instanceCount++;    // Access instance variable
        staticCount++;      // Access static variable (allowed)
        incrementStatic();  // Call static method (allowed)
    }
    
    // Static method to get static count
    public static int getStaticCount() {
        return staticCount;
    }
    
    // Instance method to get instance count
    public int getInstanceCount() {
        return instanceCount;
    }
    
    // Instance method to display both counts
    public void displayCounts() {
        System.out.println("Static count: " + staticCount);
        System.out.println("Instance count: " + instanceCount);
    }
}

// Demonstration
class CounterTest {
    public static void main(String[] args) {
        // Static method calls - no object needed
        Counter.incrementStatic();
        Counter.incrementStatic();
        System.out.println("Static count: " + Counter.getStaticCount()); // 2
        
        // Create objects and call instance methods
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        
        c1.incrementInstance(); // c1: instance=1, static=3
        c1.incrementInstance(); // c1: instance=2, static=4
        c2.incrementInstance(); // c2: instance=1, static=5
        
        System.out.println("After instance method calls:");
        c1.displayCounts(); // Static: 5, Instance: 2
        c2.displayCounts(); // Static: 5, Instance: 1 (same static, different instance)
    }
}
