import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args){


        Scanner sc = new Scanner(System.in); 
        int number=1;

         System.out.println("enter number");
         number = sc.nextInt();
        
        for( int i = 1 ; i <= 12 ; i++ ){

             int multiple = number*i;

            System.out.println(number + "*" + i + " = " + multiple );

        }
        


    sc.close();
    

    }
    
}
