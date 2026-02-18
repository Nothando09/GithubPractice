import java.util.Scanner;

public class Secretnum {

    public static void main(String[] args){

     int Secret=7;
     int guess=-1;

    Scanner sc = new Scanner(System.in);


    while(guess != Secret){
        System.out.println("Guess the number");
         guess= sc.nextInt();

         if (guess!= Secret){
            System.out.println("wrong try again");

         }
    
    }
    System.out.println("correct guess");


    } 

    
}
