public class ArrayExample {

    public static void main(String[] args){

        //1.creation and initializing
        int[] scores = {85 ,92 , 78 ,88} ;

        System.out.println("Array length :" + scores.length);
        System.out.println("First score:" + scores[0]);
        System.out.println("Last score:" + scores[scores.length-1]);

        scores[2] = 100;

        //displaying the scores using enhanced for loop
        System.out.println("\nAll scores \n using enhanced for loop:");
        for(int score : scores){
            System.out.println("score:" + score);
        }
    }
    
}
