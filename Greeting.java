import java.util.Scanner;

public class Greeting {
    public static void main (String[] args){
        String name;
        int hour;

        Scanner sc = new Scanner(System.in); 

        System.out.println("Please enter your name");
        name=sc.nextLine();
        
        System.out.println("Please enter the hour");
        hour=sc.nextInt();

        if (hour >=0 && hour <= 11){

        System.out.println("Good morning");

            
        } else if (hour >= 12 && hour <= 17){

        System.out.println("Good Afternoon");
        
         } else if (hour >=18 &&hour <=23){

        System.out.println("Good evening");

        } else {

        System.out.println("Invalid hour");

        }

        sc.close();

    }
}
