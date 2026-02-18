import java.util.Scanner;

public class Area {
    public static void main(String args[]){

        Scanner  scanner = new Scanner(System.in);

        System.out.println("enter radius");
        double radius = scanner.nextDouble();

         double Area = Math.PI *Math.pow (radius,2);
          System.out.println("Area of the circle:" + Area);

          //close scanner
          scanner.close();

    }

    
}
