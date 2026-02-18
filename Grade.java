public class Grade {

    String name;
    int age;
    double grade;

    //Constructors
    public Grade(){
    name = "Unknown"; 
    age = 18; 
    grade = 0.0;

    }

    public Grade(String name ,int age, double grade){
        this.age = age;
        this.name = name;
        this.grade = grade;

    }

    //Methods
    public void displayInfo(){
        System.out.println("name:" + "  "  + " " + name  + " " + "age:" + " " + age + " " + "grade:" + " "+ grade);

    }

    public boolean isPass(){
        if (grade >= 60){
            return true;

        }else{
            return false;

        }
    }

    public double setGrade(double newGrade){
        grade = newGrade;
        return grade;
    }
    
}

class Main{
    public static void main (String[] args){

        Grade stud1 = new Grade();
        Grade stud2 = new Grade("Thando",2,69);
      
        stud1.displayInfo();
        System.out.println("Pass status: " + stud1.isPass());

        stud2.displayInfo();
        stud2.setGrade(100);
        System.out.println("After grade update");
        stud2.displayInfo();
        System.out.println("Pass status: " + stud2.isPass()); 
        





    }
}
