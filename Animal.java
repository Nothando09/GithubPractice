public class Animal {

    String name;
    int age;

    //constructor
    public Animal(String name, int age){
       this.name = name;
       this.age = age;
    }

    //Methods
    public void eat(){
        System.out.println(name + " is eating");
    }
    
    //Method that child classes can change
    public void makeSound(){
        System.out.println(name + "makes a sound");
    }
}

//Child class

class Dog extends Animal{

    //constructor
    public Dog(String name, int age){
        super(name ,age);
    }

    @Override
    public void makeSound(){
        System.out.println(name + "barks:woof" );
    }
}
