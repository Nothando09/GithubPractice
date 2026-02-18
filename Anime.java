import java.util.ArrayList;

public class Anime {

    public void sound(){
        System.out.println("Animals make sounds");
    }    

}

class Cat extends Anime{
    @Override
    public void sound(){
        System.out.println("cat mweees");
        }
    }

class Dog extends Anime{
     @Override
     public void sound(){
         System.out.println("Dog barks");
        }
    }
class Cow extends Anime{
     @Override
     public void sound(){
         System.out.println("Cow moos");
        }
    }

 class Main{
    public static void main(String[] args){

        ArrayList<Anime> animals = new ArrayList<>();

        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Cow());

        for(Anime animal :animals ){
            animal.sound();
        }
        System.out.println();
    }
 }   


