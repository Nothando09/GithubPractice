import java.util.Scanner;

public class Sums {

    public static void main(String[] args){

        Scanner Sc = new Scanner(System.in);

        System.out.println("enter number");
        int number = Sc.nextInt();

        int sum = 0;

        for(int i = 1 ;i<=number;i++){
            sum += i;
            
        }
        System.out.println("The sum of numbers from 1 to" + " " + number +" " + "is" +" " +sum);

        }
    }
    
