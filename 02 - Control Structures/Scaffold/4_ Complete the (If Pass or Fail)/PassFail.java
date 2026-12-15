import java.util.Scanner;

public class PassFail{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        System.out.print("What is your name?: ");
        String name = input.nextLine();
        
        System.out.print("What is your grade?: ");
        int grade = input.nextInt();
        input.nextLine();
        
        String remarks = "No remarks yet";
        
        if (grade>=75){
            remarks = "Passed";
        } else{
             remarks = "Failed";
        }
        
        System.out.printf("Name: %s%nGrade: %d%nRemarks: %s", name, grade, remarks);
        
    }
}