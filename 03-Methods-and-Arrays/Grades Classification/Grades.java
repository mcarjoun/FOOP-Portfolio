import java.util.Scanner;

public class Grades{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        int gradeNumber = 0;
        int[] grades;
        int pass = 0;
        int fail = 0;
         
        
        
        //System.out.println("How many grades will you input? ");
        gradeNumber = input.nextInt();
        input.nextLine();
        
        grades = new int[(gradeNumber+1)];
        
        for(int i = 1;i<=gradeNumber;i++){
            //System.out.printf("Enter grade %d: ",i);
            grades[i] = input.nextInt();
            input.nextLine();
            
            if (grades[i]>=75){
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.printf("Results:%nPass: %d%nFail: %d%n", pass, fail);
        
        
    }
}
