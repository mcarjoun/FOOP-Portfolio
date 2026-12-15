import java.util.Scanner;

public class WorkoutCounter{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        String exerciseName = input.nextLine();

        int sets = input.nextInt();
        input.nextLine();
        
        int reps = input.nextInt();
        input.nextLine();
        
        
        System.out.printf("Exercise: %s%n", exerciseName);
        for(int s=1; s<=sets; s++){
            System.out.printf("Set: %d\t", s);
            for(int r=1; r<=reps; r++){
                System.out.printf("%d\t", r);
            }
            System.out.println(" ");
        }
        System.out.printf("Total Reps: %d",(sets*reps));
    }
}