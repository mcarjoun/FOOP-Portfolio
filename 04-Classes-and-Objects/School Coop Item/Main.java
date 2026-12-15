import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        CoopItem item1 = new CoopItem("NAME", 0.00, 0);
        
        //System.out.println("What is the name?");
        item1.setName(input.nextLine());
        
        //System.out.println("What is the price?");
        item1.setPrice(input.nextDouble());
        input.nextLine();
        
        //System.out.println("What is the stock?");
        item1.setStock(input.nextInt());
        input.nextLine();
        
        // declaring all printable things
        String name = item1.getName();
        double price = item1.getPrice();
        int stock = item1.getStock();
        
        item1.showInfo(name, price, stock);
    
        //System.out.println("What is the new price?");
        item1.setPrice(input.nextDouble());
        input.nextLine();
        System.out.println("After price update: ");

        item1.showInfo(name, price, stock);
    }
}