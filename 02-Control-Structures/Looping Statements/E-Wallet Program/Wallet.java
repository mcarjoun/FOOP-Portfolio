import java.util.Scanner;

public class Wallet{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        int choice = 0;
        double balance = 0;
        double cashIn = 0;
        double cashOut = 0;
        balance = input.nextDouble();
        
        do{
            choice = input.nextInt();
            switch(choice){
                case 1:
                    cashIn = input.nextDouble();
                    input.nextLine();
                    balance = balance + cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                    
                case 2:
                    cashOut = input.nextDouble();
                    input.nextLine();
                    if((balance-cashOut)>=0){
                        balance = balance - cashOut;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", cashOut, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                    
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                    
                case 4:
                    System.out.println("Thank you!");
                    break;
                    
                default:
                    System.out.println("Invalid choice.");
                    
            }
        } while (choice!=4);
        
        System.out.printf("Final Balance: P%.2f%n", balance);
         
    }
}