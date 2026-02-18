import java.util.Scanner;

public class Ecocash3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int currency = 0;
        int pin = 0;
        int option;
        String number;
        double amount;
        String confirm;
        String exitChoice;
        
        // Selecting currency
        while (currency != 1 && currency != 2 && currency != 3) {
            System.out.println("Please select your currency");
            System.out.println("1. Zimbabwean Gold (ZWG)");
            System.out.println("2. United States (USD)");
            System.out.println("3. Diaspora Services");
            currency = sc.nextInt();
            
            if (currency != 1 && currency != 2 && currency != 3) {
                System.out.println("Invalid currency. Please select option 1-3");
            }
        }
        
        // Currency selection
        if (currency == 1) {
            System.out.println("Welcome to Ecocash ZWG Wallet");
            System.out.println("Please enter your pin to proceed");
            pin = sc.nextInt();
            
            // PIN verification for ZWG
            if (pin == 1234) {
                System.out.println("Select option");
                System.out.println("1. Send money");
                System.out.println("2. Make payment");
                System.out.println("3. Cashout");
                option = sc.nextInt();
                
                switch (option) {
                    case 1:
                        System.out.println("Enter amount");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter recipient number");
                        number = sc.nextLine();
                        
                        // Confirmation for sending money
                        System.out.println("\n--- TRANSACTION CONFIRMATION ---");
                        System.out.println("You are about to send " + amount + " ZWG to " + number);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully sent " + amount + " ZWG to " + number);
                        } else {
                            System.out.println("Transaction cancelled");
                        }
                        break;
                        
                    case 2:
                        System.out.println("Enter amount");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter merchant number");
                        number = sc.nextLine();
                        
                        // Confirmation for payment
                        System.out.println("\n--- PAYMENT CONFIRMATION ---");
                        System.out.println("You are about to pay " + amount + " ZWG to merchant " + number);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You paid " + amount + " ZWG to " + number);
                        } else {
                            System.out.println("Payment cancelled");
                        }
                        break;
                        
                    case 3:
                        System.out.println("Enter amount to withdraw");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter agent number");
                        number = sc.nextLine();
                        
                        // Confirmation for withdrawal
                        System.out.println("\n--- WITHDRAWAL CONFIRMATION ---");
                        System.out.println("You are about to withdraw " + amount + " ZWG from agent " + number);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully withdrew " + amount + " ZWG from your account");
                        } else {
                            System.out.println("Withdrawal cancelled");
                        }
                        break;
                        
                    default:
                        System.out.println("Invalid option selected");
                        break;
                }
            } else {
                System.out.println("Invalid PIN entered for ZWG Wallet");
            }
            
        } else if (currency == 2) {
            System.out.println("Welcome to Ecocash USD Wallet");
            System.out.println("Please enter your pin to proceed");
            pin = sc.nextInt();
            
            // PIN verification for USD
            if (pin == 1234) {
                System.out.println("Select option");
                System.out.println("1. Send money");
                System.out.println("2. Make payment");
                System.out.println("3. Cashout");
                option = sc.nextInt();
                
                switch (option) {
                    case 1:
                        System.out.println("Enter amount");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter recipient number");
                        number = sc.nextLine();
                        
                        // Confirmation for sending money
                        System.out.println("\n--- TRANSACTION CONFIRMATION ---");
                        System.out.println("You are about to send $" + amount + " USD to " + number);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully sent $" + amount + " USD to " + number);
                        } else {
                            System.out.println("Transaction cancelled");
                        }
                        break;
                        
                    case 2:
                        System.out.println("Enter amount");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter merchant number");
                        number = sc.nextLine();
                        
                        // Confirmation for payment
                        System.out.println("\n--- PAYMENT CONFIRMATION ---");
                        System.out.println("You are about to pay $" + amount + " USD to merchant " + number);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully paid $" + amount + " USD to " + number);
                        } else {
                            System.out.println("Payment cancelled");
                        }
                        break;
                        
                    case 3:
                        System.out.println("Enter amount to withdraw");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        
                        // Confirmation for withdrawal
                        System.out.println("\n--- WITHDRAWAL CONFIRMATION ---");
                        System.out.println("You are about to withdraw $" + amount + " USD from your account");
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully withdrew $" + amount + " USD from your account");
                        } else {
                            System.out.println("Withdrawal cancelled");
                        }
                        break;
                        
                    default:
                        System.out.println("Invalid option selected");
                        break;
                }
            } else {
                System.out.println("Invalid PIN entered for USD Wallet");
            }
            
        } else if (currency == 3) {
            System.out.println("Welcome to Diaspora Services");
            System.out.println("Connect with your loved ones in the diaspora");
            System.out.println("Please enter your pin to proceed");
            pin = sc.nextInt();
            
            if (pin == 1234) {
                System.out.println("Select option");
                System.out.println("1. Send money to Zimbabwe");
                System.out.println("2. Check exchange rates");
                System.out.println("3. Pay school fees");
                option = sc.nextInt();
                
                switch (option) {
                    case 1:
                        System.out.println("Enter amount in USD");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter recipient number in Zimbabwe");
                        number = sc.nextLine();
                        
                        // Confirmation for sending money
                        System.out.println("\n--- TRANSACTION CONFIRMATION ---");
                        System.out.println("You are about to send $" + amount + " USD to " + number + " in Zimbabwe");
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("You successfully sent $" + amount + " USD to " + number + " in Zimbabwe");
                        } else {
                            System.out.println("Transaction cancelled");
                        }
                        break;
                        
                    case 2:
                        System.out.println("Current Exchange Rates:");
                        System.out.println("1 USD = 25.50 ZWG");
                        System.out.println("1 USD = 18.50 ZAR");
                        System.out.println("1 GBP = 1.27 USD");
                        break;
                        
                    case 3:
                        System.out.println("Enter school fee amount in USD");
                        amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter student name");
                        String studentName = sc.nextLine();
                        
                        // Confirmation for school fee payment
                        System.out.println("\n--- PAYMENT CONFIRMATION ---");
                        System.out.println("You are about to pay school fees of $" + amount + " USD for " + studentName);
                        System.out.println("Do you want to proceed? (Y/N): ");
                        confirm = sc.nextLine();
                        
                        if (confirm.equalsIgnoreCase("Y") || confirm.equalsIgnoreCase("YES")) {
                            System.out.println("School fees of $" + amount + " USD paid for " + studentName);
                        } else {
                            System.out.println("Payment cancelled");
                        }
                        break;
                        
                    default:
                        System.out.println("Invalid option selected");
                        break;
                }
            } else {
                System.out.println("Invalid PIN entered for Diaspora Services");
            }
        }
        
        // Ask if user wants to exit
        System.out.println("\nDo you want to exit the system? (Y/N): ");
        sc.nextLine(); // Clear any remaining input
        exitChoice = sc.nextLine();
        
        if (exitChoice.equalsIgnoreCase("Y") || exitChoice.equalsIgnoreCase("YES")) {
            System.out.println("Thank you for using EcoCash. Goodbye!");
        } else {
            System.out.println("Returning to main menu...");
            // Note: In a real application, you would typically loop back to the beginning
            // For this example, we'll just display a message
            System.out.println("System ended. Please restart to continue.");
        }
        
        sc.close();
    }
}
