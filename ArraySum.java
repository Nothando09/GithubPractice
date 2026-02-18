import java.util.Scanner;

public class ArraySum {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int size = sc.nextInt();

        int[] Array = new int[size];

        System.out.println("enter" + size + "integers");

        for(int i=0;i<size;i++){
            Array[i]=sc.nextInt();
        }

        int sum = 0 ;
        for(int num:Array){
            sum +=num;
            System.out.println("the sum of all elements is:" +sum);
        }
        sc.close();
    }
    
}
