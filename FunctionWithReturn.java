public class FunctionWithReturn {

    //Function that takes 2 numbers and return their sum

    public static int addNumbers(int a , int b){
        int sum = a + b;
        return sum; //returns the reslult back to whoever called the function

    }
    
    //Function that returns wether a number is even
     public static boolean isEven (int number){
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
     }

     public static void main (String[]args){

        //call funcion and store the result.
         int reslult = addNumbers(7, 3);
         System.out.println("7 + 3 = " + " " + reslult);

         //call function and use te result directly

         System.out.println("Is 10 even?" + "" + isEven(10));
         System.out.println("Is 7 even?" + " " + isEven(7));
     }
}
