import java.util.Scanner;

public class Savings{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        int weeksNeeded = 0;
        double extraMoney = 0;
        double totalSaved = 0;
        
        //System.out.println("What is the item name?: ");
        String item = input.nextLine();
        //System.out.println("How much does it cost?: ");
        double itemPrice = input.nextDouble();
        input.nextLine();
        //System.out.println("How much saved each week?: ");
        double weeklySaved = input.nextDouble();
        input.nextLine();
        
        for(int i = 1; totalSaved<itemPrice; i++){
            totalSaved = totalSaved + weeklySaved;
            System.out.printf("Week %d: P%.2f%n", i, totalSaved);
            weeksNeeded = i;
            
        }
        
        extraMoney = totalSaved - itemPrice;
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", item, weeksNeeded, extraMoney);
        
        
        
        
    }
}