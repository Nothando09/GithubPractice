import java.util.Scanner;

public class Voting {

    public static void main (String[] args){

        String name;
        int age;

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter your name ::::::::");
        name = sc.nextLine();
        
        System.out.println("Please enter your age ::::::::");
        age = sc.nextInt();

        if(age >= 18) {
            System.out.println("Hello" + name + " You are now eligible to vote" );

        } else {
            System.out.println("Hello" + " " + name + " "+ "You are not eligible to vote");
        }

    }
    
}
