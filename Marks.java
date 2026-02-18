import java.util.Scanner;

public class Marks {

    public static void main(String[] args){
        String name;
        int mark;

        Scanner sc = new Scanner(System.in) ;

        System.out.println("Enter your name");
        name=sc.nextLine();

        System.out.println("Enter mark");
        mark=sc.nextInt();

        if (mark >=0 && mark <=20){
              System.out.println("Your grade is U");
        }

              else if (mark >= 20 && mark <=30 ){
                  System.out.println("Your grade is E");
              }
              else if (mark >= 30 && mark <= 45){

                  System.out.println("Your grade is D");
              }
              else if(mark >= 45 && mark <= 50){
                 System.out.println("Your grade is C");
              }

               else if(mark >= 50 && mark <= 60){
                 System.out.println("Your grade is B");
               }

                else if(mark >= 60 && mark <= 75){
                 System.out.println("Your grade is A");
                }
                 else if(mark >= 75 && mark <= 80){
                 System.out.println("Your grade is A+");
                 }
                  else if(mark >= 80 && mark <= 100){
                 System.out.println("Your grade is O");

        }
        else {
             System.out.println("Please enter a valid mark");
        }



    }
    
}
