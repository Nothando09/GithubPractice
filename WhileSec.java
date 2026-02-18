import java.util.Scanner;

public class WhileSec {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

         int number=1;
         int sum=0;
        

        while(number != 0){

        System.out.println("enter number");
        number=sc.nextInt();
        sum += number;


        }
       
        System.out.println("sum is " + " " + sum);
        sc.close();


    }
    
}
