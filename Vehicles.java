public class Vehicles {

    public void start(){
        System.out.println("Vehicle is starting");
    }
    
}

class Car extends Vehicles{
    @Override
    public void start(){
        System.out.println("Car is starting bvroom bvroom");
    }

    public void opentrunk(){
        System.out.println("Car is opening trunk");
    }


}

class Bike extends Vehicles{
   @Override
   public void start(){
    System.out.println("Bike is starting ");
   }

   public void wheelie(){
    System.out.println("down hill");

   }
    
}

class Main{
    public static void main (String[] args){

        Vehicles vehicleCar = new Car();
        Vehicles vehicleBike = new Bike();

        vehicleCar.start();
        vehicleBike.start();

        vehicleCar.opentrunk();
        vehicleBike.wheelie();

    }
}
 
