public class Personn {
    private String name;
    private int  age;

    public Personn(String name ,int age){
        this.name = name;
        this.age = age;

    }

    public void displayinfo(){
        System.out.println("name is :" + name + " age is :" + age );
    }

    public void getAge(){
        System.out.println("age is " + age);
    }
    
    public int setAge(int age){
        return age;
    }
    public void setname(String name){
       this.name =  name;
    }
    
}

class Student extends Personn{

    String surname;

    public Student(String surname , String name ,int age){
        super(name, age);
        this.surname =  surname;
    }

    @Override
    public void displayinfo(){
        super.displayinfo();
        System.out.println(" my surname is " + this.surname);
    }
}

class Main{
    public static void main(String[] args){
         Student sd = new Student("Phiri", "helen", 9);
         sd.displayinfo();
         sd.getAge();
    
    }

}
