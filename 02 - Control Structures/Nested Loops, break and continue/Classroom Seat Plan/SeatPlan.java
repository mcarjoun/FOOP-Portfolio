import java.util.Scanner;

public class SeatPlan{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        int rows = input.nextInt();
        int columns = input.nextInt();
        int seat = 1;
        
        for (int row = 1; row <= rows; row++){
            System.out.printf("Row %d:\t", row);
            for (int col = 1; col <= columns; col++){
                System.out.printf("%d\t", seat);
                seat++;
            }
            System.out.println("");
        }
        int totalSeats = rows * columns;
        System.out.printf("Total Seats: %d", totalSeats);
    }
}