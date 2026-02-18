
public class Arraylist {
    public static void main(String args[]){
        Arraylist <String> fruits = new Arraylist<>();
        
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Carrot");
        fruits.add("Apple");

        System.out.println(fruits);
        System.out.println(fruits.get(1));
    }
    
}
