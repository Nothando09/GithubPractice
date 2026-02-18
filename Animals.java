public class Animals {
    
    String name;

    public Animals(String name){
        this.name = name;
    }
    
    public void makeSound(){
        System.out.println(name + "makes a sound");
    }
}

class Dog extends Animals{

    public Dog(String name){
        super(name);

    }

    @Override
    public void makeSound(){
        System.out.println(name +" " + "barks");
    }
}

class Main{
    public static void main(String[] args){
         Dog myDog = new Dog("Rex");
         myDog.makeSound();
    }
}
