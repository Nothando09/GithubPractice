import java.util.Scanner;


public class AreaOfRectangle {

    public static void main(String args[]){
        
    Scanner scanner = new Scanner(System.in);

    //prompting user input

    System.out.println("enter length");
    double length = scanner.nextDouble();

    System.out.println("enter width");
    double width = scanner.nextDouble();

    //calculating area and perimeter 
     double p = 2 * (width + length);
     double A = width*length;

     System.out.println("perimeter is:" + p);
     System.out.println("Area is :" + A);

     scanner.close();



    }



    
}
