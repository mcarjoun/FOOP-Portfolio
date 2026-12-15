import java.util.Scanner;

public class Budget{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("What is the group leader's name?: ");
        String leaderName = input.nextLine();
        
        System.out.print("How many people are on the trip?: ");
        int peopleNo = input.nextInt();
        
        input.nextLine();
        
        System.out.print("What is the total travel time in minutes?: ");
        int totalTime = input.nextInt();
        
        input.nextLine();
        
        System.out.print("What is the budget per person?: ");
        int budgetPer = input.nextInt();
        
        input.nextLine();
        
        double boatFare = (double) ((peopleNo * 30)*2);
        double entranceFee = (double) (peopleNo * 150);
        double cottageFee = 1500;
        double totalFee = (double) (boatFare + entranceFee + cottageFee);
        double costPer = (double) (totalFee/peopleNo);
        int timeHour = (totalTime/60);
        int timeMinute = (totalTime - (timeHour * 60));
        boolean inBudget = costPer <= budgetPer;
        
        String item = "Item";
        String amount = "Amount (P)";
        String BFitem = "Boat Fare";
        String EFitem = "Entrance Fee";
        String Citem = "Cottage";
        String Titem = "Total";
        String Pitem = "Per Person";
        String TTitem = "Travel Time";
        String WBitem = "Within Budget";
        
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%nLeader: %s%nGroup Size: %d%n%-14s%12s%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%nTravel Time: %d hr %d min%nWithin Budget: %b", leaderName, peopleNo, item, amount, BFitem, boatFare, EFitem, entranceFee, Citem, cottageFee, Titem, totalFee, Pitem, costPer, timeHour, timeMinute, inBudget);
        
        
    }
}