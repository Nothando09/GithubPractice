import java.util.Scanner;

public class Ecocash {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Please select your currency");
        System.out.println("1.Zimbabwean Gold(ZWG)");
        System.out.println("2.United States (USD)");
        System.out.println("3. Diaspora Services");

        int Currency = sc.nextInt();

        if (Currency != 1 && Currency != 2 && Currency != 3){

            System.out.println("Invalid currency ,Please select from 1-3");
        }


        switch(Currency){

             case 1:

            System.out.println("Welcome to Ecocash ZWG Wallet");
            System.out.println("Please enter your pin to proceed");

            int pin = sc.nextInt();
             if(pin ==1234){
                 
                 System.out.println("Select option");
                 System.out.println("1. Send money");
                 System.out.println("2 Make payment ");
                 System.out.println("3.Cashout");
                 System.out.println("4. Airtime and bundles");
                 System.out.println("5. Financial services");

                 int option = sc.nextInt();

                 if (option ==1){
                    System.out.println("enter amount");              
                    double amount = sc.nextDouble();
                    System.out.println("Enter number");
                     String number = sc.nextLine();
                     System.out.println("Confirm sending" + amount + "to" + number);

                     System.out.println("1.Confirm");
                     System.out.println("2.Cancel");
                      

                 }




             } else {
                System.out.println("Enter a valid");
             }

            
              




        }

    }


    
}
