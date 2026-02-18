//<T> the box created  is of type T 
public class Box<T> {

    private T item;  // store an item of whatever type T is 
 
    //method to put an item in the box
    public void setItem(T item){
        this.item = item; //saving the item
    }

    public T getItem(){
        return item;

    }

    public static void main(String args[]){

        //Box of strings
        Box<Strings> wordBox = new Box<>(); // creating a box that holds strings
        wordBox.setItem("hello");
        System.out.println(wordBox.getItem);

        //Box of integers
        Box<integers> numberBox = new Box<>();
        wordBox.setItem(42);
        System.out.println(wordBox.getItem);


    }
    
}
