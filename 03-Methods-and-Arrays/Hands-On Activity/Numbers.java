import java.util.Scanner;

public class Numbers{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        int[] numbers = {67, 0, 0, 0, 0, 0};
        for(int i = 1; i<=5; i++){
            numbers[i] = input.nextInt();
            input.nextLine();
        }
        
        System.out.printf("Your favorite numbers are:%nNumber 1: %d%nNumber 2: %d%nNumber 3: %d%nNumber 4: %d%nNumber 5: %d%n", numbers[1], numbers[2], numbers[3], numbers[4], numbers[5]);
        
    }
} 
