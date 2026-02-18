public class Person {

    String name;

    public Person(String name){
        this.name = name;
    }

    public void introduce(){
        System.out.println("Hi l am " + " " + name);
    }

    
}

class Student extends Person{

    public Student(String name){
        super(name);

    }

    @Override
    public void introduce(){
        System.out.println("Hi l am "  + name  + "l am  a student");
    }
}

class Main{
    public static void main(String[] args){
        Student student = new Student("Thando");
        student.introduce();
    }
}
