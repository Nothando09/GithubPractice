 class Main{
    public static void main (String[] args){

        Student student = new Student("Thando",12,89.9);

        System.out.println(student.getAge());
        student.setAge(34);   
        
    }
}
class Student {

    private String name;
    private int age;
    private double grade;

    //Constructor

    public Student(String name , int age , double grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    //getters & //setters

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

     public int getAge(){
        return age;
    }

     public void setAge(int age){
        this.age = age; 
    }

     public double getGrade(){
        return grade;
    }

     public void setGrade(double grade){
        this.grade = grade;
    }

    
}

