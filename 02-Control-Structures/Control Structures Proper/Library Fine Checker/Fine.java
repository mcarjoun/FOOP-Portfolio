import java.util.Scanner;

public class Fine{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        //System.out.print("Name?: ");
        String name = input.nextLine();
        
        //System.out.print("Book type?: ");
        char type = input.next().charAt(0);
        
        //System.out.print("Days overdue?: ");
        int days = input.nextInt();
        input.nextLine();
        
        double ratePerDay;
        
        if(type=='R'){
            ratePerDay = 20.00;
        } else if (type=='F'){
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double fine = (double) (days*ratePerDay);
        
        if(fine>=100){
            System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: Suspended", name, days, fine);
        } else {
            System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: Allowed", name, days, fine);

        }
        

    }
}