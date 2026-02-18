import java.util.Scanner;
import java.util.Random; //for generating random numbers .

public class JokeGenerator {
    public static void main(String[] args){

        Scanner sc = new  Scanner(System.in);
        Random random = new Random(); //random object to generate random numbers.



        String[] jokes = {
            "Why don't scientists trust atoms? Because they make up everything!",
            "Why did the programmer quit his job? He didn't get arrays!",
            "Why do Java developers wear glasses? Because they can't C#!",
            "How many programmers does it take to change a light bulb? None, that's a hardware problem!",
            "Why did the computer go to the doctor? Because it had a virus!",
            "What's a computer's favorite snack? Microchips!",
            "Why don't robots ever panic? They have nerves of steel!",
            "What do you call a programmer from Finland? Nerdic!",
            "Why did the developer go broke? Because he used up all his cache!",
            "What's the object-oriented way to become wealthy? Inheritance!"


        };

        System.out.println("Welcome to Random joke generator");
        System.out.println("================================");

        String choice = "";  //initializing this so that while loop can start

        //equalsIgnoranceCase()--compares strings ignoring uppercase/lowecase

        System.out.println("\nPress Enter to get a random joke (or type 'quit' to exit:");
         int codePoint = 0x1F602;
         System.out.println(codePoint);

        choice = sc.nextLine();

        if(!choice.equalsIgnoreCase("quit")){

            int randomIndex = random.nextInt(jokes.length);

            String randomjoke = jokes[randomIndex];

            System.out.println("\n😄 Here's your joke:");
            System.out.println("\"" + randomjoke + "\"");
            System.out.println("==========================================");

        }

 
        System.out.println("\nThanks for using the Joke Generator! Keep laughing! 😊");
        sc.close();

    }

    
}
