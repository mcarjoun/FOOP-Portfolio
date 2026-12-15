import java.util.Scanner;

public class Checker{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        //System.out.print("What is your name?: ");
        String name = input.nextLine();
        
        //System.out.print("What is your first quarter grade?");
        int grade1 = input.nextInt();
        input.nextLine();
        
        //System.out.print("What is your second quarter grade?");
        int grade2 = input.nextInt();
        input.nextLine();
        
        //System.out.print("What is your third quarter grade?");
        int grade3 = input.nextInt();
        input.nextLine();
        
        //System.out.print("What is your fourth quarter grade?");
        int grade4 = input.nextInt();
        input.nextLine();
        
        double average = (double)(grade1+grade2+grade3+grade4)/4;
        String descriptor = " ";
        String remarks = " ";
        String honors = " ";
        
        // descriptors
        if(average>=90){
            descriptor = "Outstanding";
        } else if (average>=85 && average<90){
            descriptor = "Very Satisfactory";
        } else if (average>=80 && average<85){
            descriptor = "Satisfactory";
        } else if (average>=75 && average<80){
            descriptor = "Fairly Satisfactory";
        } else{
            descriptor = "Did Not Meet Expectations";
        }
        
        // remarks
        if(average>=75){
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        // honors
        if(average>=98){
            honors = "With Highest Honors";
        } else if (average>=95 && average<98){
            honors = "With High Honors";
        } else if (average>=90 && average<95){
            honors = "With Honors";
        } else {
            honors = "None";
        }
        
        System.out.printf("Name: %s%nAverage: %.2f%nDescriptor: %s%nRemarks: %s%nHonor: %s%n", name, average, descriptor, remarks, honors);
        
    }
}