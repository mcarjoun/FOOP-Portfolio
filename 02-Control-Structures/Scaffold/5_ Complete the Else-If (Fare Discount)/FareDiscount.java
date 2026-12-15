import java.util.Scanner;

public class FareDiscount{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        System.out.println("Enter passenger type. S for Students, C for Senior Citizens, P for PWD, R for Regulars.");
        char passengerType = input.next().charAt(0);
        String passenger = "No passenger type!";
        double fare = 13;
        
        if(passengerType=='S'){
            passenger = "Student";
            fare = (double) (fare-(fare*0.20));
        } 
        else if(passengerType=='C'){
            passenger = "Senior Citizen";
            fare = (double) (fare-(fare*0.20));
        }  
        else if(passengerType=='P'){
            passenger = "PWD";
            fare = (double) (fare-(fare*0.20));
        }
        else if(passengerType=='R'){
            passenger = "Regular";
        } 
        else{
            passenger = "Invalid passenger type entered!";
        }

        
        System.out.printf("Passenger: %s%nFare: P%.2f", passenger, fare);
        
    }
}