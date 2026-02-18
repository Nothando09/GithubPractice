public class GradeFunction2 {
   
    public static String gradeChecker(int grade){

        if (grade < 0 || grade > 100){
            System.out.println("Invalid grade");
            return "?";
        }

        //Convert grade to category for switch statement
        int gradeCategory = grade / 10;

        switch (gradeCategory) {
             case 10: //100
             case 9:  //90-99
                 System.out.println("A");
                 return "A";

             case 8: //80-89
                 System.out.println("B");
                 return "B";

             case 7: //70-79
                 System.out.println("C");
                 return "C";

             case 6: //60-69
                 System.out.println("D");
                 return "D";

             default: //0-59 (all F grades)
                 System.out.println("F");
                 return "F";
        }
    }

    public static void main(String[] args){
        String result = gradeChecker(72);
        System.out.println("Grade received: " + result);
        
        // Test edge cases
        System.out.println("\nTesting other grades:");
        gradeChecker(45); // Should be F
        gradeChecker(0);  // Should be F
        gradeChecker(100); // Should be A
    }
}