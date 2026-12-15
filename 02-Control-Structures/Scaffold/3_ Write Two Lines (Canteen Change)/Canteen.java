import java.util.Scanner;

public class Canteen{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        System.out.print("How much is the meal?: ");
        double price = input.nextDouble();
        
        input.nextLine();
        
        System.out.print("How many meals are you buying?: ");
        int amount = input.nextInt();
        
        input.nextLine();
        
        System.out.print("How much cash are you giving?: ");
        double payment = input.nextDouble();
        
        input.nextLine();
        
        double total = (double) (price * amount);
        double change = (double) (payment - total);
        
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f", total, payment, change);
        
    }
}