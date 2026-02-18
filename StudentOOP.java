public class StudentOOP {

    //Attributes-describe the student

    String name;
    int age;
    String grade;

    //Cnstructor-Creates a new student object
    //It runs automatically when you create a new student

    public StudentOOP(String studentName, int studentAge, String studentGrade){
        name = studentName;
        age = studentAge;
        grade = studentGrade;
        System.out.println("New student created " + "" + name);
    }

    //Methods==things that the student can do

    //Method to display student information
     public void displayInfo(){
        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Grade:" + grade);
        System.out.println("======");
     }

     //Method to simulate studying
     public void study(String subject){
        System.out.println(name + " is studying  " + subject);
     }

     //Method to have birthday(increases age)
     public void havebirthday(){
        age++;
        System.out.println("Happy birthday " + name + "! You are now " + age + " years old") ;
     }


}


//Separate class to use our student
  class StudentTest {
     public static void main (String[] args){

        //Create objects

        StudentOOP student1 = new StudentOOP("Alice", 16 ,"10th grade");
        StudentOOP student2 = new StudentOOP("Thando", 15, "9th grade");

        //Use the objects -call their methods
        student1.displayInfo();
        student1.study("Physics");
        student1.havebirthday();

        System.out.println(); //empty line

        student2.displayInfo();
        student2.study("Science");
     }


 }

