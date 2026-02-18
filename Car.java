public class Car {
    String brand;
    int year;
    String color;
    
    public Car(){
        this.brand = "unknown";
        this.year = 2021;
        this.color = "red";
    }
    
    public Car(String brand){
        this.brand = brand;
    }
    
    public Car(String brand, int year, String color){
        this.brand = brand;
        this.year = year;
        this.color = color;
    }
}

class Main{
    public static void main(String[] args){
        Car car1 = new Car();
        
        Car car2 = new Car("Toyota");
        
        Car car3 = new Car("honda", 2020, "silver"); 

        System.out.println("car1:" + car1.brand + "," + car1.color + "," + car1.year);
        System.out.println("car2:" + car2.brand);
        System.out.println("car3:" + car3.year);
    }
}