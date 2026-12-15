import java.util.Scanner;

public class Order{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        String meal = "None found";
        double price = 0;
        
        //System.out.print("What meal number?: ");
        int mealNumber = input.nextInt();
        
        input.nextLine();
        
        //System.out.print("How many?: ");
        int quantity = input.nextInt();
        
        switch (mealNumber) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
        }
        
        double total = (double) price * quantity;
        
        if(mealNumber==0 || mealNumber>=5){
            System.out.print("Invalid meal number.");
        } else {
                    System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%nTotal: P%.2f%n", meal, price, quantity, total);

        }
        


        
        
    }
}