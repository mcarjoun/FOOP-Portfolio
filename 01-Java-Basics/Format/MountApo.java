public class MountApo{
    public static void main(String[] args){
        String mountName = "Mount Apo";
        int mountHeight = 2954;
        double heightMeters = (double) mountHeight * 3.28084;
        
        System.out.printf("Mountain: %s%nHeight: %d meters%nHeight in feet: %.2f", mountName, mountHeight, heightMeters);
    }
    
}