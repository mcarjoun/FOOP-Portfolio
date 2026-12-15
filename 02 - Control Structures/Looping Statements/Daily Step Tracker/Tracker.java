import java.util.Scanner;

public class Tracker{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        //System.out.print("How many days?: ");
        int totalDays = input.nextInt();
        input.nextLine();
        
        int todaySteps = 0;
        int totalSteps = 0;
        int goalReached = 0;
        // days goal reached will be: check if reached 10,000 steps then goalReached = currentDay !!
        
        // loopcount = 1, continue until currentDay is greater than totalDays, at the end of each loop add one day (move on to the next day)
        for(int currentDay = 1; currentDay<=totalDays; currentDay++){
            // System.out.print("How many steps on day "+currentDay+"?");
            todaySteps = input.nextInt();
            input.nextLine();
            System.out.println("Day "+currentDay+": "+todaySteps+" steps");
            totalSteps = totalSteps + todaySteps;
            
            if(todaySteps>=10000){
                goalReached = goalReached + 1;
            }
        }
        
        
        
        double averageSteps = (double) totalSteps / totalDays;
        System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d", totalSteps, averageSteps, goalReached);
        
        
    }
}