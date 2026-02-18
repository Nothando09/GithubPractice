import java.util.Scanner;

public class ArrayLargestElement {

    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);

    System.out.println("enter array size");
    int size = sc.nextInt();

    int[] array = new int[size];

    System.out.println("enter"+ size + "elements in your array");

    for(int i= 0;i<size;i++){
        array[i] =sc.nextInt();
        int largest = array[0];
     
        if(array[i]>largest){
            largest=array[i];
                 
        System.out.println("largest elment in the array is :"+ largest);
        sc.close();
    }
}
    }
}
     
     




    


    

