import java.util.Scanner;

public class Shirt{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("How many shirts?: ");
        int shirtNo = input.nextInt();
        
        input.nextLine();
        
        System.out.print("Buyer name?: ");
        String buyerName = input.nextLine();
        
        System.out.print("Size?: ");
        char size = input.next().charAt(0);
        
        input.nextLine();
        
        System.out.print("Amount paid?: ");
        double amountPaid = input.nextDouble();
        
        input.nextLine();
        
        int shirtPacks = shirtNo / 5; 
        int looseShirts = shirtNo % 5;
        double totalCost = (double) shirtNo * 285;
        double balance = (double) totalCost - amountPaid;
        int percentPaid = (int) (amountPaid / totalCost * 100);
        boolean fullyPaid = amountPaid >= totalCost;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully paid: %b", 
                            buyerName, size, shirtNo, shirtPacks, looseShirts, totalCost, amountPaid, balance, percentPaid, fullyPaid);
         
        
        
    }
}