import java.util.Scanner;

public class Condo{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        int firstFloor = input.nextInt();
        input.nextLine();
        
        int lastFloor = input.nextInt();
        input.nextLine();
        
        int floorUnits = input.nextInt();
        input.nextLine();
        
        int totalUnits = 0;
        
        for(int floor = firstFloor; floor<=lastFloor; floor++){
            if (floor==13){
                continue;
            } else {
                System.out.printf("Floor %d:\t", floor);
            }
            
            for(int unit = 1; unit <= floorUnits; unit++){
                System.out.printf("%d\t",(floor*100+unit));
                totalUnits++;
            }
            System.out.println(" ");
        }
        System.out.printf("Total Units: %d", totalUnits);
    }
}