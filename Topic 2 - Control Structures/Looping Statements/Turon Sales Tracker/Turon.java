import java.util.Scanner;

public class Turon{
    public static void main(String[] args){
        Scanner input= new Scanner (System.in);
        
        // declares
        int todaySold = 0;
        int totalSold = 0;
        double totalSales = 0;
        double avgPerDay = 0;
        int daysSoldOut = 0;
        
        // System.out.println("How many school days?: ");
        int days = input.nextInt();
        input.nextLine();
        
        for(int i = 1; i<=days;i++){
            // System.out.println("How much sold today?: ");
            todaySold = input.nextInt();
            input.nextLine();
            totalSold = totalSold + todaySold; 
            System.out.println("Day "+i+": "+todaySold+" pieces");
            
            if(todaySold>=120){
                daysSoldOut = daysSoldOut + 1;
            }
        }
        
        // calculates
        totalSales = (double) totalSold * 15;
        avgPerDay = (double) totalSold/days;
        
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d", totalSold, totalSales, avgPerDay, daysSoldOut);
        
        
        
        
        
    }
}