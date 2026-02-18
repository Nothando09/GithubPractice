public class StudentGrades {
    public static void main(String[] args){
         int[] grades = {85 ,67 ,92 ,78};

         System.out.println("Original grades");
         for (int i = 0 ; i< grades.length ; i++){
            System.out.println("grades" + (i+1) +":" + grades[i]);
         }

         //Printing the highest grade
            int highest = grades[0];
            for( int grade : grades){
                if(grade > highest){
                    highest = grade;
                }
            }
            System.out.println("highest grade:" + highest);

         

         //finding the highest grade
          int count = 0;
          for (int grade : grades){
            if(grade > 70){
                count++;
            }
          }
          System.out.println("students with grade above 70 :" + count);
        

          grades[1] = 95;

          System.out.println("After updating the 2nd grade");
          for( int i = 0; i<grades.length ;i++){
            System.out.println("Grade" + (i+1) +": " + grades[i]);
          }

          
    
    }

 

}
