import java.util.Scanner;

public class Perimeter {
    public static void main(String args[]){

        Scanner scanner  =  new Scanner(System.in);

        //prompting user for radius
        System.out.println("Enter radius");
         double radius = scanner.nextDouble();

         double perimeter = 2*Math.PI*radius;

         System.out.println("perimeter is :" +  perimeter);

         //Close scanner
         scanner.close();
    }
    
}
