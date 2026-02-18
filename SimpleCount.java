import java.util.Scanner;

public class SimpleCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a number");
        int limit = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= limit; i++ ){
            if (i % 2 == 0){
                count++; 
                System.out.println("even number at:" + i);
            }
        }
            System.out.println("total even nums found:" + count);
        
    sc.close();

    }
    
}
