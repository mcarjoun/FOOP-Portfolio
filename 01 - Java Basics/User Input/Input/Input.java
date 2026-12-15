import java.util.Scanner;

public class Input{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("What is your name: ");
        String name = input.nextLine();
        
        System.out.print("What is your Written Work average: ");
        double averageWW = input.nextDouble();
        
        input.nextLine();
        
        System.out.print("What is your Performance Task average: ");
        double averagePT = input.nextDouble();
        
        // Grade before exam
        double beforeExam = (double) (averageWW * 0.20) + (averagePT * 0.50);
        
        // Exam Score Needed
        double scoreNeeded = (double) (75 - beforeExam) / 0.3; 
        // NEED TWO DECIMAL POINTS!!!? DOUBLE ONLY GIVES ONE & make sure formula is correct
        
        // Highest possible grade
        double highestPossible = (double) (100 * 0.3) + beforeExam;
        
        System.out.printf("Name: %s%nWritten Work: %.2f%nPerformance Task: %.2f%nGrade Before Exam: %.2f%nExam Score Needed: %.2f%nHighest Possible Grade: %.2f", name, averageWW, averagePT, beforeExam, scoreNeeded, highestPossible);
        
        
    }
}
