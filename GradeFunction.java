public class GradeFunction {
    public static char gradeChecker(int grade) {
        if (grade >= 90 && grade <= 100) {
            System.out.println("A");
            return 'A';
        } else if (grade >= 80 && grade <= 89) {
            System.out.println("B");
            return 'B';
        } else if (grade >= 70 && grade <= 79) {
            return 'C';
        } else if (grade >= 60 && grade <= 69) {
            System.out.println("D");
            return 'D';
        } else if (grade >= 0 && grade <= 59) {
            System.out.println("F");
            return 'F';
        } else {
            System.out.println("Invalid grade");
            return '?'; // or throw an exception
        }
    }
    
    public static void main(String[] args) {
        char result = gradeChecker(72);
        System.out.println("Grade received: " + result);
    }
}