import java.util.Scanner;


public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number");
        int number = sc.nextInt();

        int originalNumber = number;
        int digitCount = 0;


        //handling special case of 0
        if (number == 0){
            digitCount = 1;

        } else{

            number = Math.abs(number);

            while(number > 0){
                digitCount++;
                number = number / 10;
            }
        }

        
    }


    
}
