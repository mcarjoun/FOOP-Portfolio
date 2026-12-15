import java.util.Scanner;

public class Allowance{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in); 
        
        System.out.print("What is your name?: ");
        String name = input.nextLine();
        
        System.out.print("How much is your weekly allowance?: ");
        double weekly = input.nextDouble();
        
        input.nextLine();
        
        double daily = (double) (weekly/5);
        
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f", name, weekly, daily);
    }
}