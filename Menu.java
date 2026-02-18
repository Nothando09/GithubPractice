import java.util.Scanner;

public class Menu {

    public static void main(String[] args){
        char option;

        Scanner sc = new Scanner(System.in);


         System.out.println("A-Add item");
         System.out.println("B-View item");
         System.out.println("C-Delete item");
         System.out.println("D-Exit");

         System.out.println("choose an option");

         option=sc.nextLine().charAt(0);

        
          switch(option){

            case'A':
            System.out.println("Add item");
            break;

            case'B':
            System.out.println("View item");
            break;

            case'C':
            System.out.println("Delete item");
            break;

            case'D':
            System.out.println("Exit");
            break;


            default:
            System.out.println("Invalid option");


          }
          sc.close();
          



    }
    
}
