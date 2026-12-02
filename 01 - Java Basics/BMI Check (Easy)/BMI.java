import java.util.Scanner;

public class BMI{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        //System.out.print("Name: ");
        String name = input.nextLine();
        
       //System.out.print("Weight in kilograms: ");
        double weight = input.nextDouble();
        
        input.nextLine();
        
        //System.out.print("Height in centimeters: ");
        double heightCM = input.nextDouble();
        
        input.nextLine();
        
        double heightM = (double) heightCM/100;
        
        double bmi = weight/(heightM * heightM);
        
        boolean normalBmi = bmi >= 18.5 && bmi < 25.0;
        
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b", name, weight, heightM, bmi, normalBmi);
        
        
    }
}