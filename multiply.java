import java.util.Scanner;

public class multiply {

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("enter number");
        int number = sc.nextInt();

        for( int i = 1; i <= 13; i++ ){
            int result = number * i;
            System.out.println(number + "*" + i + "=" + result );
          
        }


    }
    
}
