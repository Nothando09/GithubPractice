public class BankAccount {

    public String accountNumber;
    private double balance;


     public BankAccount(String accountNumber){
        this.accountNumber =accountNumber;
        
     }
   

    public double deposit(double amount){
        balance += amount;
        return amount;

    }

    public  double withdrawal(double amount){
        balance -= amount;
        return amount;

    }
   
    public double getBalance(){
        return balance;
    }
    
}

class Main{
    public static void main(String[] args){
       
         BankAccount acc = new BankAccount("1234") ;
         acc.deposit(12.0);
         acc.withdrawal(10.0);
         System.out.println("Balance is :" + acc.getBalance());

   

    }
}
